package ca.sheridancollege.stripegroup.controllers;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.stripe.exception.StripeException;

import ca.sheridancollege.stripegroup.beans.Payment;
import ca.sheridancollege.stripegroup.services.PaymentService;
import ca.sheridancollege.stripegroup.services.StripeCheckoutService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/payments")
@AllArgsConstructor
public class PaymentController {

    private PaymentService paymentService;

    private StripeCheckoutService stripeCheckoutService;

    @GetMapping
    public List<Payment> findAll() {

        return paymentService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Payment> findById(@PathVariable Long id) {

        return paymentService.findById(id);
    }

    // Creates the actual Stripe checkout
    @CrossOrigin(origins = "${store.frontend-url}")
    @PostMapping("/checkout/{productId}")
    public Map<String, String> createCheckout(
            @PathVariable Long productId)
            throws StripeException {

        String url =
                stripeCheckoutService.createCheckout(productId);

        return Map.of("url", url);
    }

    // Check payment status
    @CrossOrigin(origins = "${store.frontend-url}")
    @PostMapping("/verify/{sessionId}")
    public Map<String, String> verify(
            @PathVariable String sessionId)
            throws StripeException {

        String status =
                stripeCheckoutService.verify(sessionId);

        return Map.of("status", status);
    }

    
    @PostMapping("/webhook")
    public void receiveWebhook(
            @RequestBody String payload,
            @RequestHeader("Stripe-Signature") String signature)
            throws StripeException {

        stripeCheckoutService.receiveWebhook(
                payload, signature);
    }

    // Handles Stripe API errors
    @ExceptionHandler(StripeException.class)
    @ResponseStatus(HttpStatus.BAD_GATEWAY)
    public void stripeError() {

    }
}