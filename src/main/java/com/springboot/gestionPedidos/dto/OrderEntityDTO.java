package com.springboot.gestionPedidos.dto;

import com.springboot.gestionPedidos.entity.Customer;
import com.springboot.gestionPedidos.entity.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;

public class OrderEntityDTO {

    private final Long id;
    private final LocalDateTime orderDate;
    private final CustomerDTO customer;

    private final OrderStatus status;

    private final List<OrderItemDTO> items;


    public OrderEntityDTO(Long id, LocalDateTime orderDate, CustomerDTO customer, OrderStatus status, List<OrderItemDTO> items) {
        this.id = id;
        this.orderDate = orderDate;
        this.customer = customer;
        this.status = status;
        this.items = items;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public CustomerDTO getCustomer() {
        return customer;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<OrderItemDTO> getItems() {
        return items;
    }

}
