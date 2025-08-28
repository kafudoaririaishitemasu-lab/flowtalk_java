package flowtalk.example.FlowTalk.Authentication;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    public static final String SECRET_KEY = "WzIwZjQxZTg3YzFiM2E0ZDQ5NjM0OTczZDUwM2FkNmQwZTE2M2QyM2ZmNzEwY2MwYmFkZTVjZGI3ZmYzMw=="; // Use environment variable in production
    private final long EXPIRATION_TIME = 3600000; // 1 hour in milliseconds

    // Generate Token
    public String generateToken(String userId) {
        return Jwts.builder()
                .setSubject(userId)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }

    // Validate Token
    public boolean validateToken(String token) {
        try {
            // Parse the token and validate the signature
            Jws<Claims> claims = Jwts.parserBuilder()
                    .setSigningKey(SECRET_KEY)
                    .build()
                    .parseClaimsJws(token);

            // Check if the token is expired
            Date expiration = claims.getBody().getExpiration();
            if (expiration != null && expiration.before(new Date())) {
                System.out.println("Token is expired");
                return false; // Token is expired
            }

            return true; // Token is valid
        } catch (ExpiredJwtException e) {
            System.out.println("Token is expired");
            return false;
        } catch (JwtException | IllegalArgumentException e) {
            System.out.println("Invalid JWT token: " + e.getMessage());
            return false; // Token is invalid
        }
    }


    // Extract UserId
    public String extractUserId(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}

