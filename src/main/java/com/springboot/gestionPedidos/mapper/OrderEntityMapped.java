package com.springboot.gestionPedidos.mapper;

import com.springboot.gestionPedidos.dto.CustomerDTO;
import com.springboot.gestionPedidos.dto.OrderEntityDTO;
import com.springboot.gestionPedidos.dto.OrderItemDTO;
import com.springboot.gestionPedidos.entity.OrderEntity;
import com.springboot.gestionPedidos.entity.OrderItem;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderEntityMapped {

    private final CustomerMapped customerMapped;
    private final OrderItemMapped orderItemMapped;

    public OrderEntityMapped(CustomerMapped customerMapped,
                             OrderItemMapped orderItemMapped) {
        this.customerMapped = customerMapped;
        this.orderItemMapped = orderItemMapped;
    }

    public OrderEntityDTO toDTO(OrderEntity order) {
        if (order == null) {
            return null;
        }
        CustomerDTO customerDTO = customerMapped.toDTO(order.getCustomer());

        List<OrderItemDTO> orderItemDTO =
                order.getItems()
                        .stream()
                        .map(orderItemMapped::toDTO)
                        .toList();

        return new OrderEntityDTO(
                order.getId(),
                order.getOrderDate(),
                customerDTO,
                order.getStatus(),

                orderItemDTO
        );
    }

    public OrderEntity toEntity(OrderEntityDTO dto) {
        if (dto == null) {
            return null;
        }
        OrderEntity order = new OrderEntity();
        order.setId(dto.getId());
        order.setOrderDate(dto.getOrderDate());
        order.setStatus(dto.getStatus());

        order.setCustomer(
                customerMapped.toEntity(dto.getCustomer())
        );
        List<OrderItem> orderItem =
                dto.getItems()
                        .stream()
                        .map(orderItemMapped::toEntity)
                        .toList();

        order.setItems(orderItem);
        return order;

    }
}
