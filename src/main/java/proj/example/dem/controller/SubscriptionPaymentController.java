package proj.example.dem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import proj.example.dem.model.SubscriptionPayment;
import proj.example.dem.service.SubscriptionPaymentService;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class SubscriptionPaymentController {

    private final SubscriptionPaymentService subscriptionPaymentService;

    public SubscriptionPaymentController(SubscriptionPaymentService subscriptionPaymentService) {
        this.subscriptionPaymentService = subscriptionPaymentService;
    }

    // Get all subscription payments
    @GetMapping("/get")
    public List<SubscriptionPayment> getAllPayments() {
        return subscriptionPaymentService.getAllPayments();
    }

    // Get subscription payment by ID
    @GetMapping("/{id}")
    public ResponseEntity<SubscriptionPayment> getPaymentById(@PathVariable Long id) {
        SubscriptionPayment payment = subscriptionPaymentService.getPaymentById(id);
        return ResponseEntity.ok(payment);
    }

    // Create a new subscription payment
    @PostMapping("/post")
    public ResponseEntity<SubscriptionPayment> createPayment(@RequestBody SubscriptionPayment subscriptionPayment) {
        SubscriptionPayment newPayment = subscriptionPaymentService.createPayment(subscriptionPayment);
        return ResponseEntity.ok(newPayment);
    }

    // Update an existing subscription payment
    @PutMapping("/{id}")
    public ResponseEntity<SubscriptionPayment> updatePayment(@PathVariable Long id, @RequestBody SubscriptionPayment updatedPayment) {
        SubscriptionPayment updated = subscriptionPaymentService.updatePayment(id, updatedPayment);
        return ResponseEntity.ok(updated);
    }

    // Delete a subscription payment
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        subscriptionPaymentService.deletePayment(id);
        return ResponseEntity.noContent().build();
    }
}
