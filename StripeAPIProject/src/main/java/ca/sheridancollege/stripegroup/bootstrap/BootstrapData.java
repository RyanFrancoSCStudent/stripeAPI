package ca.sheridancollege.stripegroup.bootstrap;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import ca.sheridancollege.stripegroup.beans.Product;
import ca.sheridancollege.stripegroup.repositories.ProductRepository;
import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class BootstrapData implements CommandLineRunner {
	
	private ProductRepository productRepository; 
	
	//runs when the application starts 
	public void run(String... args) throws Exception{ 
		
	
		Product product1 = Product.builder().name("Black Shirt").description("Gilden Shirt").price(1000L).imagePath("/assets/images/blackshirt.jpg").build();
				
	
		Product product2 = Product.builder().name("White Shirt").description("Gilden Shirt").price(1000L).imagePath("/assets/images/whiteshirt.jpg").build();
		
		//saves products to the in memory h2 database 
		productRepository.save(product1); 
		productRepository.save(product2);
	}

}
