package com.springboot.gestionPedidos.service;

import com.springboot.gestionPedidos.dto.OrderEntityDTO;
import com.springboot.gestionPedidos.entity.OrderStatus;
import com.springboot.gestionPedidos.projection.GetOrderCustomer;

import java.util.List;

public interface OrderEntityService {

    OrderEntityDTO createOrder(Long customerId);

    OrderEntityDTO addItem(Long orderId, Long productId, Integer quantity);

    OrderEntityDTO cancelOrder(Long orderId);

    OrderEntityDTO findById(Long OrderId);

    List<GetOrderCustomer> getOrderAndCustomer();

}
