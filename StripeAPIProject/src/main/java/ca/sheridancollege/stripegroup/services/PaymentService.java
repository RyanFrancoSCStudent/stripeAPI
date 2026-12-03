package ca.sheridancollege.stripegroup.services;

import java.util.List;
import java.util.Optional;

import ca.sheridancollege.stripegroup.beans.Payment;

public interface PaymentService {

	public List<Payment> findAll(); 
	
	
	public Optional<Payment> findById(Long id); 
	

	public Payment save(Payment payment); 
	
	
	public Optional<Payment> findBySessionId(String sessionId); 

}
