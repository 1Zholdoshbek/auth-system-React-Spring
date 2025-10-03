package com.auth.service;

import com.auth.entity.RefreshToken;
import com.auth.entity.User;

public interface RefreshTokenService {

    RefreshToken createRefreshToken(User user);

    RefreshToken verifyExpiration(RefreshToken token);

    RefreshToken findByToken(String token);

    void revokeAllUserTokens(User user);
}
