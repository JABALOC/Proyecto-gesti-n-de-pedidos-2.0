package com.springboot.gestionPedidos.service.impl;

import com.springboot.gestionPedidos.dto.OrderEntityDTO;
import com.springboot.gestionPedidos.entity.*;
import com.springboot.gestionPedidos.exception.IllegalArgumentException;
import com.springboot.gestionPedidos.exception.ResponseNotFoundException;
import com.springboot.gestionPedidos.mapper.OrderEntityMapped;
import com.springboot.gestionPedidos.projection.GetOrderCustomer;
import com.springboot.gestionPedidos.repository.CustomerRepository;
import com.springboot.gestionPedidos.repository.OrderEntityRepository;
import com.springboot.gestionPedidos.repository.OrderItemRepository;
import com.springboot.gestionPedidos.repository.ProductRepository;
import com.springboot.gestionPedidos.service.OrderEntityService;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderEntityServiceImpl implements OrderEntityService {

    private final Logger log = LoggerFactory.getLogger(OrderEntityServiceImpl.class);

    private final OrderEntityRepository orderEntityRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;
    private final OrderEntityMapped orderEntityMapped;

    public OrderEntityServiceImpl(OrderEntityRepository orderEntityRepository,
                                  OrderEntityMapped orderEntityMapped,
                                  CustomerRepository customerRepository,
                                  OrderItemRepository orderItemRepository,
                                  ProductRepository productRepository
                            ) {
        this.orderEntityRepository = orderEntityRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
        this.orderEntityMapped = orderEntityMapped;
    }


    @Override
    @Transactional
    public OrderEntityDTO createOrder(Long customerId) {
        log.info("Crear pedido para un cliente");

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new ResponseNotFoundException("Cliente no encontrado"));
        OrderEntity order = new OrderEntity();
        order.setCustomer(customer);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.CREATED);

        return orderEntityMapped.toDTO(orderEntityRepository.save(order));
    }

    @Override
    @Transactional
    public OrderEntityDTO addItem(Long orderId, Long productId, Integer quantity) {
        log.info("Añadir un producto a un pedido");

        OrderEntity order = orderEntityRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResponseNotFoundException("Pedido no encontrado"));
        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new ResponseNotFoundException("Producto no enconrado"));
        if(product.getStock() < quantity) {
            throw new IllegalArgumentException("No hay stock suficiente");
        }

        product.setStock(product.getStock() - quantity);
        if (product.getStock() == 0) {
            product.setActive(false);
        }

        OrderItem orderItem = new OrderItem();
        orderItem.setOder(order);
        orderItem.setProduct(product);
        orderItem.setQuantity(quantity);
        orderItem.setUnitPrice(product.getPrice());

        orderItemRepository.save(orderItem);
        productRepository.save(product);

        return orderEntityMapped.toDTO(order);
    }

    @Override
    @Transactional
    public OrderEntityDTO cancelOrder(Long orderId) {
        log.info("cancelar pedido y devolver a stock");

        OrderEntity orderEntity = orderEntityRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResponseNotFoundException("pedido no encontrado"));

        orderEntity.setStatus(OrderStatus.CANCELLED);

        orderEntity.getItems().forEach(orderItem -> {
            Product product = orderItem.getProduct();
            product.setStock(product.getStock() + orderItem.getQuantity());
            if (product.getStock() > 0) {
                product.setActive(true);
            }
            productRepository.save(product);
        });

        return orderEntityMapped.toDTO(orderEntity);
    }


    @Override
    public OrderEntityDTO findById(Long id) {
        log.info("Esta es la orden con número de id {}", id);
        OrderEntity orderEntity = orderEntityRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseNotFoundException("No se ha podido encontrar el pedido con id " + id));
        return orderEntityMapped.toDTO(orderEntity);
    }

    public List<GetOrderCustomer> getOrderAndCustomer() {
        return orderEntityRepository.getOrderAndCustomer();
    }

}
