package fr.iscod.coworkia.services;

import io.jsonwebtoken.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.Date;
import static java.lang.String.format;

@Service
public class JwtService {

    private final String key = "ZOjuWmJVLzIC605ObEAWwk3xts67MzLG";
    private final String issuer = "fr.iscod";

    public boolean validate(String token) {
        try {
            Jwts.parser().setSigningKey(key).parseClaimsJws(token);
            return true;
        } catch (SignatureException e) {
            System.out.println("Token signature problem");
        } catch (MalformedJwtException e) {
            System.out.println("Token malformed");
        } catch (UnsupportedJwtException e) {
            System.out.println("Token unsupported");
        } catch (ExpiredJwtException e) {
            System.out.println("Token expired");
        } catch (IllegalArgumentException e) {
            System.out.println("Arg not valid");
        }
        return false;
    }

    public String getUsername(String token) {
        Claims claims = Jwts.parser().setSigningKey(key).parseClaimsJws(token).getBody();
        return claims.getSubject().split(",")[0];
    }

    public String generateToken(Authentication authentication) {
        return Jwts.builder()
                .setSubject(format("%s", authentication.getName()))
                .setIssuer(issuer)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000)) // 1 week
                .signWith(SignatureAlgorithm.HS512, key).compact();
    }
}
