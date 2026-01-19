package com.springboot.gestionPedidos.repository;

import com.springboot.gestionPedidos.entity.Product;
import com.springboot.gestionPedidos.projection.ViewNameAndPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Product findByName(String name);

    @Query("SELECT p FROM Product p WHERE p.name LIKE %:filter%")
    List<Product> findByQueryName(@Param("filter") String name);

    @Query("SELECT p FROM Product p WHERE p.active = true")
    List<Product> findActiveProduct();

    @Query("SELECT p FROM Product p WHERE p.stock > 0")
    List<Product> findByStock();

    @Query("SELECT p FROM Product p WHERE p.stock < 10")
    List<Product> findByLowStock();

    @Query("SELECT p FROM Product p WHERE p.stock > :stock")
    List<Product> selectStock(@Param("stock") Integer stock);

    @Query("SELECT p FROM Product p WHERE p.price < :price")
    List<Product> findByPrice(@Param("price") Double price);

    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice ORDER BY p.price ASC ")
    List<Product> findByPriceMinMax(@Param("minPrice") Double minPrice, @Param("maxPrice") Double maxPrice);

    @Query("SELECT p.name AS name, p.price AS price FROM Product p WHERE p.active = false")
    List<ViewNameAndPrice> getNameGetPriceByIfActive();
}
