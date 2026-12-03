package ca.sheridancollege.stripegroup.implementations;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import ca.sheridancollege.stripegroup.beans.Product;
import ca.sheridancollege.stripegroup.repositories.ProductRepository;
import ca.sheridancollege.stripegroup.services.ProductService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductImpl implements ProductService{
	
	
	private ProductRepository productRepository; 
	
	
	@Override
	public List<Product> findAll(){ 
		return productRepository.findAll();
	}
	

	@Override
	  public Optional<Product> findById(Long id) {
	        return productRepository.findById(id);
	    }
	

}
