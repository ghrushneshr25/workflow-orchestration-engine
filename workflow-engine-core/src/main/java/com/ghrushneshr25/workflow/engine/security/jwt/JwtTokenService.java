package com.ghrushneshr25.workflow.engine.security.jwt;

import io.jsonwebtoken.Jwts;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;

import java.time.Instant;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JwtTokenService {

        private final SecretKey secretKey;

        public String generateToken(
                        String subject,
                        List<String> scopes) {

                Instant now = Instant.now();

                return Jwts.builder()
                                .subject(subject)
                                .claim(
                                                "scope",
                                                String.join(" ", scopes))
                                .issuedAt(Date.from(now))
                                .expiration(
                                                Date.from(
                                                                now.plusSeconds(3600)))

                                .signWith(
                                                secretKey)

                                .compact();
        }
}