package fullstack2da.payment.security;

import org.springframework.stereotype.Component;

@Component
public class JwtVerifier {
  private java.security.Key key() {
    String secret = System.getenv("AUTH_JWT_SECRET");
    if (secret == null || secret.isBlank()) throw new RuntimeException("jwt_secret_missing");
    return io.jsonwebtoken.security.Keys.hmacShaKeyFor(secret.getBytes(java.nio.charset.StandardCharsets.UTF_8));
  }

  public void requireRole(String authHeader, String role) {
    if (authHeader == null || !authHeader.startsWith("Bearer ")) throw new RuntimeException("unauthorized");
    String token = authHeader.substring(7);
    io.jsonwebtoken.Claims claims = io.jsonwebtoken.Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token).getBody();
    Object roles = claims.get("roles");
    java.util.List<?> list = roles instanceof java.util.List<?> l ? l : java.util.List.of(roles);
    if (list == null || list.stream().noneMatch(r -> String.valueOf(r).equals(role))) throw new RuntimeException("forbidden");
  }
}

