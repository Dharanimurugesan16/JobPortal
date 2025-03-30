package proj.example.dem.service;

import org.springframework.stereotype.Service;
import proj.example.dem.model.SubscriptionPayment;
import proj.example.dem.repository.SubscriptionPaymentRepository;

import java.util.List;

@Service
public class SubscriptionPaymentService {

    private final SubscriptionPaymentRepository subscriptionPaymentRepository;

    public SubscriptionPaymentService(SubscriptionPaymentRepository subscriptionPaymentRepository) {
        this.subscriptionPaymentRepository = subscriptionPaymentRepository;
    }

    // Get all subscription payments
    public List<SubscriptionPayment> getAllPayments() {
        return subscriptionPaymentRepository.findAll();
    }

    // Get subscription payment by ID (without Optional)
    public SubscriptionPayment getPaymentById(Long id) {
        return subscriptionPaymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SubscriptionPayment not found with ID: " + id));
    }

    // Create a new subscription payment
    public SubscriptionPayment createPayment(SubscriptionPayment subscriptionPayment) {
        return subscriptionPaymentRepository.save(subscriptionPayment);
    }

    // Update an existing subscription payment
    public SubscriptionPayment updatePayment(Long id, SubscriptionPayment updatedPayment) {
        SubscriptionPayment existingPayment = getPaymentById(id);
        
        existingPayment.setAmount(updatedPayment.getAmount());
        existingPayment.setPaymentDate(updatedPayment.getPaymentDate());
        existingPayment.setStatus(updatedPayment.getStatus());
        existingPayment.setPaymentMethod(updatedPayment.getPaymentMethod());
        existingPayment.setValidUntil(updatedPayment.getValidUntil());
        
        return subscriptionPaymentRepository.save(existingPayment);
    }

    // Delete a subscription payment
    public void deletePayment(Long id) {
        SubscriptionPayment existingPayment = getPaymentById(id);
        subscriptionPaymentRepository.delete(existingPayment);
    }
}
