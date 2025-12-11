package fullstack2da.payment.security;

import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
@Order(1)
public class SecurityFilter extends OncePerRequestFilter {
  private java.security.Key key() {
    String secret = System.getenv("AUTH_JWT_SECRET");
    if (secret == null || secret.isBlank()) throw new RuntimeException("jwt_secret_missing");
    return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
  }

  private boolean requiresUser(HttpServletRequest req) {
    String uri = req.getRequestURI();
    String method = req.getMethod();
    if ("OPTIONS".equalsIgnoreCase(method)) return false;
    if (uri.startsWith("/v3/api-docs") || uri.startsWith("/swagger-ui")) return false;
    return uri.startsWith("/api/v1/payments/checkout") && "POST".equalsIgnoreCase(method);
  }

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
      throws ServletException, java.io.IOException {
    try {
      if (requiresUser(request)) {
        String auth = request.getHeader("Authorization");
        if (auth == null || !auth.startsWith("Bearer ")) {
          response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
          return;
        }
        String token = auth.substring(7);
        Claims claims = Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token).getBody();
        Object roles = claims.get("roles");
        List<?> list = roles instanceof List<?> l ? l : List.of(roles);
        boolean isUser = list != null && list.stream().anyMatch(r -> String.valueOf(r).equals("USER") || String.valueOf(r).equals("ADMIN"));
        if (!isUser) {
          response.setStatus(HttpServletResponse.SC_FORBIDDEN);
          return;
        }
      }
      filterChain.doFilter(request, response);
    } catch (Exception e) {
      response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    }
  }
}

