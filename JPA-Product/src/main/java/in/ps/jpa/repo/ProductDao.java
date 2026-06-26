package in.ps.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ps.jpa.Entity.Product;

public interface ProductDao extends JpaRepository<Product, Integer> {

}
