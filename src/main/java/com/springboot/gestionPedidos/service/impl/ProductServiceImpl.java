package com.springboot.gestionPedidos.service.impl;

import com.springboot.gestionPedidos.dto.ProductDTO;
import com.springboot.gestionPedidos.entity.Product;
import com.springboot.gestionPedidos.exception.ResponseNotFoundException;
import com.springboot.gestionPedidos.mapper.ProductMapped;
import com.springboot.gestionPedidos.projection.ViewNameAndPrice;
import com.springboot.gestionPedidos.repository.ProductRepository;
import com.springboot.gestionPedidos.service.ProductService;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static tools.jackson.databind.type.LogicalType.Collection;

@Service
public class ProductServiceImpl implements ProductService {

    private final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

    private final ProductRepository productRepository;
    private final ProductMapped productMapped;

    public ProductServiceImpl(ProductRepository productRepository, ProductMapped productMapped) {
        this.productRepository = productRepository;
        this.productMapped = productMapped;
    }

    @Override
    public List<ProductDTO> findAll() {
        log.info("Se muestran todos los productos");
        return productRepository.findAll()
                .stream()
                .map(productMapped::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDTO findById(Long id) {
        log.info("Este es el producto con id {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseNotFoundException("No se ha podido encontrar el id " + id));
        return productMapped.toDTO(product);
    }

    @Override
    @Transactional
    public ProductDTO save(ProductDTO productDTO) {
        log.info("Se va a guardar el producto con nombre: {}", productDTO.getName());
        Product product = productMapped.toEntity(productDTO);
        productRepository.save(product);
        return productMapped.toDTO(product);
    }

    @Override
    @Transactional
    public ProductDTO update(Long id, ProductDTO productDTO) {
        log.info("Se actualiza el producto con id {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseNotFoundException("No se ha podido encontrar el producto con id " + id));
        product.setName(productDTO.getName());
        product.setPrice(productDTO.getPrice());
        product.setStock(productDTO.getStock());
        product.setActive(productDTO.getActive());
        return productMapped.toDTO(product);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        log.info("Se va a eliminar el producto con id {}", id);
        if (!productRepository.existsById(id)) {
            throw new ResponseNotFoundException("No existe el producto con id " + id);
        }
        productRepository.deleteById(id);
    }

    @Override
    public ProductDTO findByName(String name) {
        log.info("Buscar producto por el nombre: '{}'", name);
        Product product = productRepository.findByName(name);
        return productMapped.toDTO(product);
    }

    @Override
    public List<ProductDTO> findAllActive() {
        log.info("Buscar todos los productos activos");
        return productRepository.findAll()
                .stream()
                .filter(Product::getActive)
                .map(productMapped::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDTO> findAllDesactive() {
        log.info("Buscar todos los productos desactivados");
        return productRepository.findAll()
                .stream()
                .filter(product -> !product.getActive())
                .map(productMapped::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ProductDTO desactive(Long id, Boolean active) {
        log.info("Activar/Desactivar producto con id {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseNotFoundException("No se ha encontrado producto con id " + id));
        product.setActive(active);
        return productMapped.toDTO(product);

    }

    // Consultas con @Query

    @Override
    public List<ProductDTO> findByQueryName(String name) {
        log.info("Obtener productos por nombre");

        return productRepository.findByQueryName(name)
                .stream()
                .map(productMapped::toDTO)
                .toList();
    }

    @Override
    public List<ProductDTO> findActiveProduct() {
        log.info("Obtener productos activos");

        return productRepository.findActiveProduct()
                .stream()
                .map(productMapped::toDTO)
                .toList();
    }

    @Override
    public List<ProductDTO> findByStock() {
        log.info("Obtener productos cuyo stock sea mayor que 0");

        return productRepository.findByStock()
                .stream()
                .map(productMapped::toDTO)
                .toList();
    }

    @Override
    public List<ProductDTO> findByLowStock() {
        log.info("Consulta de stock inferior a 10");

        return productRepository.findByLowStock()
                .stream()
                .map(productMapped::toDTO)
                .toList();
    }

    @Override
    public List<ProductDTO> selectStock(Integer stock) {
        log.info("Selccionado el stock mínimo para la busqueda");

        return productRepository.selectStock(stock)
                .stream()
                .map(productMapped::toDTO)
                .toList();
    }

    @Override
    public List<ProductDTO> findByPrice(Double price) {
        log.info("Seleccionado el precio máximo pra la busqueda");

        return productRepository.findByPrice(price)
                .stream()
                .map(productMapped::toDTO)
                .toList();
    }

    @Override
    public List<ProductDTO> findByPriceMinMax(Double minPrice, Double maxPrice){
        log.info("Muestra precios Min y Max y ordena de menor a mayor");

        return productRepository.findByPriceMinMax(minPrice, maxPrice)
                .stream()
                .map(productMapped::toDTO)
                .toList();

    }

    @Override
    public List<ViewNameAndPrice> getNameGetPriceByIfActive() {
        log.info("Recibe nombre y Precio si está activo");

        return productRepository.getNameGetPriceByIfActive();
    }



}
