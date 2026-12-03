package ca.sheridancollege.stripegroup.beans;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Product {

	//generates unique id for every product
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private long id; 
	
	
	private String name; 
	
	private String description; 
	
	private Long price; 
	
	private String imagePath; 
	
	
}
