package ca.sheridancollege.stripegroup.implementations;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import ca.sheridancollege.stripegroup.beans.Payment;
import ca.sheridancollege.stripegroup.repositories.PaymentRepository;
import ca.sheridancollege.stripegroup.services.PaymentService;
import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor

public class PaymentImpl implements PaymentService {
	
	private PaymentRepository paymentRepository; 
	
	
	@Override 
	public List<Payment> findAll(){ 
		return paymentRepository.findAll(); 
		
		
	}


	@Override 
	public Optional<Payment> findById(Long id){ 
		return paymentRepository.findById(id); 
		
		
	}


	@Override
	public Payment save(Payment payment) {
	    return paymentRepository.save(payment);
	}


	@Override 
	public Optional<Payment> findBySessionId(String sessionId){
		return paymentRepository.findBySessionId(sessionId);
	}
}
