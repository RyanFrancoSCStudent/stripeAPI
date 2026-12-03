package ca.sheridancollege.stripegroup.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ca.sheridancollege.stripegroup.beans.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long>{
	
	
//optional is a sort way for a if statment. saying it may or may not be there also finds payment using session id 
	public Optional<Payment> findBySessionId(String sessionId); 
	
}
