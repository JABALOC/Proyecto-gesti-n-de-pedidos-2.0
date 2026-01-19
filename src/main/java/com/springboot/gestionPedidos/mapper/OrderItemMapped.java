package com.springboot.gestionPedidos.mapper;

import com.springboot.gestionPedidos.dto.OrderItemDTO;
import com.springboot.gestionPedidos.entity.OrderItem;
import org.springframework.stereotype.Component;

@Component
public class OrderItemMapped {

    private final ProductMapped productMapped;

    public OrderItemMapped(ProductMapped productMapped) {
        this.productMapped = productMapped;
    }

    public OrderItemDTO toDTO(OrderItem orderItem) {
        if(orderItem == null) {
            return null;
        }
        return new OrderItemDTO(
                orderItem.getId(),
                null,
                productMapped.toDTO(orderItem.getProduct()),
                orderItem.getQuantity(),
                orderItem.getUnitPrice()
        );
    }

    public OrderItem toEntity(OrderItemDTO dto) {
        if (dto == null) {
            return null;
        }
        OrderItem orderItem = new OrderItem();
        orderItem.setId(dto.getId());
        orderItem.setQuantity(dto.getQuantity());
        orderItem.setUnitPrice(dto.getUnitPrice());
        orderItem.setProduct(
                productMapped.toEntity(dto.getProductDTO())
        );
        return orderItem;
    }
}
