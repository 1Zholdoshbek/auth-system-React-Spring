package com.auth.service;

import com.auth.dto.AuthResponseDto;
import com.auth.dto.LoginRequestDto;
import com.auth.dto.RefreshTokenRequestDto;
import com.auth.dto.RegisterRequestDto;

public interface AuthService {

    AuthResponseDto register(RegisterRequestDto request);

    AuthResponseDto login(LoginRequestDto request);

    AuthResponseDto refreshToken(RefreshTokenRequestDto request);

    void logout(String refreshToken);
}
