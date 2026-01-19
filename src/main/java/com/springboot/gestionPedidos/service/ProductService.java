package com.springboot.gestionPedidos.service;

import com.springboot.gestionPedidos.dto.ProductDTO;
import com.springboot.gestionPedidos.entity.Product;
import com.springboot.gestionPedidos.projection.ViewNameAndPrice;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductService {

    List<ProductDTO> findAll();

    ProductDTO findById(Long id);

    ProductDTO save(ProductDTO productDTO);

    ProductDTO update(Long id, ProductDTO productDTO);

    void deleteById(Long id);

    ProductDTO findByName(String name);

    List<ProductDTO> findAllActive();

    List<ProductDTO> findAllDesactive();

    ProductDTO desactive(Long id, Boolean active);

    //@Query
    List<ProductDTO> findByQueryName(String name);

    List<ProductDTO> findActiveProduct();

    List<ProductDTO> findByStock();

    List<ProductDTO> selectStock(Integer stock);

    List<ProductDTO> findByLowStock();

    List<ProductDTO> findByPrice(Double price);

    List<ProductDTO> findByPriceMinMax(Double minPrice, Double maxPrice);

    List<ViewNameAndPrice> getNameGetPriceByIfActive();
}
