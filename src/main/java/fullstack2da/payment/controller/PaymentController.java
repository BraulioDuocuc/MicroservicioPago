package fullstack2da.payment.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import fullstack2da.payment.dto.PaymentResponse;
import fullstack2da.payment.service.PaymentService;
import fullstack2da.payment.security.JwtVerifier;

@RestController
@RequestMapping("/api/v1/payments")
@CrossOrigin(origins = "http://localhost:5173")
public class PaymentController {
  private final PaymentService service;
  private final JwtVerifier auth;

  public PaymentController(PaymentService service, JwtVerifier auth) {
    this.service = service;
    this.auth = auth;
  }

  @PostMapping("/checkout")
  public ResponseEntity<PaymentResponse> checkout(@RequestParam(name = "cartId") Long cartId, @org.springframework.web.bind.annotation.RequestHeader(name = "Authorization", required = false) String authHeader) {
    try {
      auth.requireRole(authHeader, "USER");
      PaymentResponse response = service.checkout(cartId, authHeader);
      return ResponseEntity.ok(response);
    } catch (Exception e) {
      return ResponseEntity.badRequest().build();
    }
  }
}
