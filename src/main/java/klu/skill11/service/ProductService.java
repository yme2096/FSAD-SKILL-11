package klu.skill11.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import klu.skill11.model.Product;
import klu.skill11.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    ProductRepository repo;

    public Product save(Product p){
        return repo.save(p);
    }

    public List<Product> getAll(){
        return repo.findAll();
    }

    public Product getById(int id){
        return repo.findById(id).orElse(null);
    }

    public void delete(int id){
        repo.deleteById(id);
    }
}