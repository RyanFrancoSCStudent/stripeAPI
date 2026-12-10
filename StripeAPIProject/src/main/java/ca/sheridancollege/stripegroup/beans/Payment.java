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
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;

@Data 
@Entity
@Builder 
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; 
	
	private Long amount; 
	
	private String currency; 
	private String status; 
	
	@JsonIgnore
	@Column(unique = true, nullable = false)
	private String sessionId;
	

	@ManyToOne 
	private Product product; 
	
	
	

}
