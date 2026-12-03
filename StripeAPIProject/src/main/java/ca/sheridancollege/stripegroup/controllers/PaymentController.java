package ca.sheridancollege.stripegroup.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ca.sheridancollege.stripegroup.beans.Payment;

import ca.sheridancollege.stripegroup.services.PaymentService;

import lombok.AllArgsConstructor;



@RestController
@RequestMapping("/api/v1/payments")
@AllArgsConstructor
public class PaymentController {

    private PaymentService paymentService;


    @GetMapping
    public List<Payment> findAll() {
        return paymentService.findAll();
    }

  
    @GetMapping("/{id}")
    public Optional<Payment> findById(@PathVariable Long id) {
        return paymentService.findById(id);
    }
}