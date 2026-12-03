package ca.sheridancollege.stripegroup.beans;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@Entity
@Builder 
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
	
	//generates unique id for each payment 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; 
	
	private Long amount; 
	
	private String currency; 
	private String status; 
	
	private String sessionId; 
	
	// allows many payments to the same product (many to one) 
	@ManyToOne 
	private Product product; 
	
	
	

}
