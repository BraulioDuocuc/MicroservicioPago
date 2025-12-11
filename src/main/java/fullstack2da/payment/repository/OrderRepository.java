package fullstack2da.payment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import fullstack2da.payment.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
  List<Order> findByUserId(String userId);
}
