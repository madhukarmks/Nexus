package com.nexushr.domain.service;

import com.nexushr.common.exception.BusinessException;
import com.nexushr.common.exception.ResourceNotFoundException;
import com.nexushr.domain.dto.AuthRequests;
import com.nexushr.domain.dto.AuthResponses;
import com.nexushr.domain.model.PlatformRole;
import com.nexushr.domain.model.RefreshToken;
import com.nexushr.domain.model.RoleType;
import com.nexushr.domain.model.UserAccount;
import com.nexushr.domain.repository.PlatformRoleRepository;
import com.nexushr.domain.repository.RefreshTokenRepository;
import com.nexushr.domain.repository.UserAccountRepository;
import com.nexushr.domain.security.JwtProperties;
import com.nexushr.domain.security.JwtTokenProvider;
import java.time.OffsetDateTime;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthApplicationService {

    private final UserAccountRepository userAccountRepository;
    private final PlatformRoleRepository platformRoleRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final JwtProperties jwtProperties;

    public AuthApplicationService(UserAccountRepository userAccountRepository,
                                  PlatformRoleRepository platformRoleRepository,
                                  RefreshTokenRepository refreshTokenRepository,
                                  PasswordEncoder passwordEncoder,
                                  AuthenticationManager authenticationManager,
                                  JwtTokenProvider jwtTokenProvider,
                                  JwtProperties jwtProperties) {
        this.userAccountRepository = userAccountRepository;
        this.platformRoleRepository = platformRoleRepository;
        this.refreshTokenRepository = refreshTokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
        this.jwtProperties = jwtProperties;
    }

    @Transactional
    public AuthResponses.TokenPair signUp(AuthRequests.SignUpRequest request) {
        if (userAccountRepository.existsByUsername(request.username()) || userAccountRepository.existsByEmail(request.email())) {
            throw new BusinessException("User already exists");
        }

        RoleType roleType = request.role() == null ? RoleType.EMPLOYEE : RoleType.valueOf(request.role().toUpperCase());
        PlatformRole role = platformRoleRepository.findByName(roleType)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));

        UserAccount user = new UserAccount();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setRole(role);
        user = userAccountRepository.save(user);

        return issueTokens(user);
    }

    public AuthResponses.TokenPair login(AuthRequests.LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserAccount user = (UserAccount) authentication.getPrincipal();
        return issueTokens(user);
    }

    @Transactional
    public AuthResponses.TokenPair refresh(AuthRequests.RefreshRequest request) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(request.refreshToken())
                .filter(token -> token.getExpiresAt().isAfter(OffsetDateTime.now()))
                .orElseThrow(() -> new BusinessException("Refresh token is invalid or expired"));
        return issueTokens(refreshToken.getUser());
    }

    public AuthResponses.AuthUser currentUser() {
        UserAccount user = (UserAccount) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return new AuthResponses.AuthUser(user.getId(), user.getUsername(), user.getEmail(), user.getRole().getName().name());
    }

    @Transactional
    public void logout(String refreshToken) {
        refreshTokenRepository.deleteByToken(refreshToken);
    }

    private AuthResponses.TokenPair issueTokens(UserAccount user) {
        String accessToken = jwtTokenProvider.generateAccessToken(user);
        String refreshTokenValue = jwtTokenProvider.generateRefreshToken(user);

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        refreshToken.setToken(refreshTokenValue);
        refreshToken.setExpiresAt(OffsetDateTime.now().plusSeconds(jwtProperties.refreshTokenTtlSeconds()));
        refreshTokenRepository.save(refreshToken);

        return new AuthResponses.TokenPair(
                accessToken,
                refreshTokenValue,
                "Bearer",
                jwtProperties.accessTokenTtlSeconds()
        );
    }
}

