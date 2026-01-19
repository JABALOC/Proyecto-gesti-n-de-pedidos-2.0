package com.springboot.gestionPedidos.service.impl;

import com.springboot.gestionPedidos.dto.OrderItemDTO;
import com.springboot.gestionPedidos.entity.OrderItem;
import com.springboot.gestionPedidos.exception.ResponseNotFoundException;
import com.springboot.gestionPedidos.mapper.OrderItemMapped;
import com.springboot.gestionPedidos.repository.OrderItemRepository;
import com.springboot.gestionPedidos.service.OrderItemService;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderItemServiceImpl implements OrderItemService {

    private final Logger log = LoggerFactory.getLogger(OrderItemServiceImpl.class);

    private final OrderItemRepository orderItemRepository;
    private final OrderItemMapped orderItemMapped;

    public OrderItemServiceImpl(OrderItemRepository orderItemRepository,
                                OrderItemMapped orderItemMapped) {
        this.orderItemRepository = orderItemRepository;
        this.orderItemMapped = orderItemMapped;
    }


    @Override
    public OrderItemDTO findById(Long id) {
        log.info("Se muestra el pedido con id {}", id);
        OrderItem orderItem = orderItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseNotFoundException("No se ha encontrado el pedido con id " + id));
        return orderItemMapped.toDTO(orderItem);
    }

    @Override
    public List<OrderItemDTO> getAll() {
        log.info("Obtener todos los pedidos");
        return orderItemRepository.findAll()
                .stream()
                .map(orderItemMapped::toDTO)
                .toList();
    }


    @Override
    @Transactional
    public void deleteById(Long id) {
        log.info("Se elimina el pedido con id {}", id);
        if (!orderItemRepository.existsById(id)) {
            throw new ResponseNotFoundException("No se ha encontrado el pedido con id " +id);
        }
        orderItemRepository.deleteById(id);
    }

}
