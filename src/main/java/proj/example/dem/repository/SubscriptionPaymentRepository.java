package proj.example.dem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import proj.example.dem.model.SubscriptionPayment;

public interface SubscriptionPaymentRepository extends JpaRepository<SubscriptionPayment, Long> {
}
