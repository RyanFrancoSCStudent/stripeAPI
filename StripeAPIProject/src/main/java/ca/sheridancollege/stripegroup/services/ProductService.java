package ca.sheridancollege.stripegroup.services;

import java.util.List;
import java.util.Optional;

import ca.sheridancollege.stripegroup.beans.Product;

public interface ProductService {
	

	public List<Product> findAll(); 
	

	
	public Optional<Product> findById(Long id);
	

}
