package klu.skill11.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import klu.skill11.model.Product;

public interface ProductRepository extends JpaRepository<Product,Integer>{

}