package fr.iscod.coworkia.services;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;

@Service
public class JwtService {

    private static final Logger log = LoggerFactory.getLogger(JwtService.class);
    private static final String ISSUER = "fr.iscod";
    private static final int MIN_KEY_BYTES = 64;

    private final SecretKey key;
    private final Duration expiration;
    private final JwtParser parser;

    public JwtService(@Value("${jwt.secret:}") String secret,
                      @Value("${jwt.expiration:PT8H}") Duration expiration) {
        this.key = buildKey(secret);
        this.expiration = expiration;
        this.parser = Jwts.parser().verifyWith(key).requireIssuer(ISSUER).build();
    }

    public boolean validate(String token) {
        try {
            parser.parseSignedClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            log.debug("Token refusé : {}", e.getMessage());
            return false;
        }
    }

    public String getUsername(String token) {
        return parser.parseSignedClaims(token).getPayload().getSubject();
    }

    public String generateToken(Authentication authentication) {
        Instant now = Instant.now();
        return Jwts.builder()
                .subject(authentication.getName())
                .issuer(ISSUER)
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plus(expiration)))
                .signWith(key, Jwts.SIG.HS512)
                .compact();
    }

    private static SecretKey buildKey(String secret) {
        if (secret == null || secret.isBlank()) {
            log.warn("Aucune variable JWT_SECRET : clé temporaire générée, les tokens seront invalidés au redémarrage");
            return Jwts.SIG.HS512.key().build();
        }
        byte[] bytes = Decoders.BASE64.decode(secret);
        if (bytes.length < MIN_KEY_BYTES) {
            throw new IllegalStateException("JWT_SECRET doit faire au moins 512 bits (64 octets encodés en Base64)");
        }
        return Keys.hmacShaKeyFor(bytes);
    }
}
