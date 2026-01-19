package com.springboot.gestionPedidos.mapper;

import com.springboot.gestionPedidos.dto.ProductDTO;
import com.springboot.gestionPedidos.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapped {

    public ProductDTO toDTO(Product product) {
        if (product == null) {
            return null;
        }
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStock(),
                product.getActive()
        );
    }

    public Product toEntity(ProductDTO dto) {
        if (dto == null) {
            return null;
        }
        Product product = new Product();
        product.setId(dto.getId());
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());
        product.setActive(dto.getActive());
        return product;
    }
}
