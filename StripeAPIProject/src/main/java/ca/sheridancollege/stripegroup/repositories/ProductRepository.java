package ca.sheridancollege.stripegroup.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import ca.sheridancollege.stripegroup.beans.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
