package com.springboot.gestionPedidos.service;

import com.springboot.gestionPedidos.dto.OrderItemDTO;
import com.springboot.gestionPedidos.entity.OrderItem;

import java.util.List;

public interface OrderItemService {

    OrderItemDTO findById(Long id);

    List<OrderItemDTO> getAll();

    void deleteById(Long id);


}
