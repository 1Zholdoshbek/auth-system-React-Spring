package com.auth.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auth.dto.AuthResponseDto;
import com.auth.dto.LoginRequestDto;
import com.auth.dto.RefreshTokenRequestDto;
import com.auth.dto.RegisterRequestDto;
import com.auth.service.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "API для регистрации и входа пользователей")
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Регистрация нового пользователя", 
               description = "Создает нового пользователя и возвращает JWT токен")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Пользователь успешно зарегистрирован",
                     content = @Content(schema = @Schema(implementation = AuthResponseDto.class))),
        @ApiResponse(responseCode = "400", description = "Ошибка валидации данных"),
        @ApiResponse(responseCode = "409", description = "Email уже зарегистрирован")
    })
    @PostMapping("/register")
    public ResponseEntity<AuthResponseDto> register(@Valid @RequestBody RegisterRequestDto request) {
        AuthResponseDto response = authService.register(request);
        ResponseCookie cookie = buildRefreshCookie(response.getRefreshToken(), response.getRefreshTokenExpiresAt());
        return ResponseEntity.status(HttpStatus.CREATED)
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(sanitize(response));
    }

    @Operation(summary = "Вход в систему", 
               description = "Аутентифицирует пользователя и возвращает access и refresh токены")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешный вход",
                     content = @Content(schema = @Schema(implementation = AuthResponseDto.class))),
        @ApiResponse(responseCode = "400", description = "Ошибка валидации данных"),
        @ApiResponse(responseCode = "401", description = "Неверный email или пароль")
    })
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@Valid @RequestBody LoginRequestDto request) {
        AuthResponseDto response = authService.login(request);
        ResponseCookie cookie = buildRefreshCookie(response.getRefreshToken(), response.getRefreshTokenExpiresAt());
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(sanitize(response));
    }

    @Operation(summary = "Обновить access token", 
               description = "Использует refresh token для получения нового access token")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Токен успешно обновлен",
                     content = @Content(schema = @Schema(implementation = AuthResponseDto.class))),
        @ApiResponse(responseCode = "403", description = "Невалидный или истекший refresh token")
    })
    @PostMapping("/refresh")
    public ResponseEntity<AuthResponseDto> refreshToken(
            HttpServletRequest httpRequest,
            @RequestBody(required = false) RefreshTokenRequestDto request
    ) {
        String tokenFromBody = request != null ? request.getRefreshToken() : null;
        if (tokenFromBody == null) {
            // try read from cookie
            if (httpRequest.getCookies() != null) {
                for (var c : httpRequest.getCookies()) {
                    if ("refreshToken".equals(c.getName())) {
                        tokenFromBody = c.getValue();
                        break;
                    }
                }
            }
        }
        AuthResponseDto response = authService.refreshToken(new RefreshTokenRequestDto(tokenFromBody));
        ResponseCookie cookie = buildRefreshCookie(response.getRefreshToken(), response.getRefreshTokenExpiresAt());
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(sanitize(response));
    }

    @Operation(summary = "Выход из системы", 
               description = "Отзывает refresh token пользователя")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешный выход"),
        @ApiResponse(responseCode = "403", description = "Невалидный refresh token")
    })
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
            HttpServletRequest httpRequest,
            @RequestBody(required = false) RefreshTokenRequestDto request
    ) {
        String token = request != null ? request.getRefreshToken() : null;
        if (token == null && httpRequest.getCookies() != null) {
            for (var c : httpRequest.getCookies()) {
                if ("refreshToken".equals(c.getName())) {
                    token = c.getValue();
                    break;
                }
            }
        }
        if (token != null) {
            authService.logout(token);
        }
        // clear cookie
        ResponseCookie clear = ResponseCookie.from("refreshToken", "")
                .httpOnly(true)
                .secure(false) // set true in prod behind HTTPS
                .sameSite("Lax")
                .path("/api/auth")
                .maxAge(0)
                .build();
        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, clear.toString()).build();
    }

    private ResponseCookie buildRefreshCookie(String token, java.time.LocalDateTime expiresAt) {
        long maxAge = 7 * 24 * 60 * 60; // fallback 7 days
        try {
            long seconds = java.time.Duration.between(java.time.LocalDateTime.now(), expiresAt).getSeconds();
            if (seconds > 0) maxAge = seconds;
        } catch (Exception ignored) {}
        return ResponseCookie.from("refreshToken", token)
                .httpOnly(true)
                .secure(false) // set true in prod
                .sameSite("Lax")
                .path("/api/auth")
                .maxAge(maxAge)
                .build();
    }

    // Ensure refreshToken is not sent in body to client
    private AuthResponseDto sanitize(AuthResponseDto dto) {
        dto.setRefreshToken(null);
        return dto;
    }
}
