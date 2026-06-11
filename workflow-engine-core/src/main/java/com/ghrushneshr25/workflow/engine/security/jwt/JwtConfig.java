package com.ghrushneshr25.workflow.engine.security.jwt;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;

import javax.crypto.SecretKey;

import io.jsonwebtoken.security.Keys;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;

@Configuration
public class JwtConfig {

        @Value("${security.jwt.secret}")
        private String jwtSecret;

        @Bean
        public SecretKey jwtSigningKey() {

                return Keys.hmacShaKeyFor(
                                jwtSecret.getBytes());
        }

        @Bean
        public JwtDecoder jwtDecoder(
                        SecretKey secretKey) {

                return NimbusJwtDecoder
                                .withSecretKey(secretKey)
                                .macAlgorithm(MacAlgorithm.HS512)
                                .build();
        }
}