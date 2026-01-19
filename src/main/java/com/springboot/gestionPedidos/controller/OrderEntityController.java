package com.springboot.gestionPedidos.controller;

import com.springboot.gestionPedidos.dto.OrderEntityDTO;
import com.springboot.gestionPedidos.entity.OrderStatus;
import com.springboot.gestionPedidos.projection.GetOrderCustomer;
import com.springboot.gestionPedidos.service.OrderEntityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderEntityController {

    private final OrderEntityService orderEntityService;

    public OrderEntityController(OrderEntityService orderEntityService) {
        this.orderEntityService = orderEntityService;
    }

    @PostMapping("/create/{customerId}")
    public ResponseEntity<OrderEntityDTO> createOrder(@PathVariable Long customerId) {
        return ResponseEntity.ok(orderEntityService.createOrder(customerId));
    }

    @PostMapping("/{orderId}/add/{productId}/{quantity}")
    public ResponseEntity<OrderEntityDTO> addItem(@PathVariable Long orderId,
                                  @PathVariable Long productId,
                                  @PathVariable Integer quantity) {
        return ResponseEntity.ok(orderEntityService.addItem(orderId, productId, quantity));
    }

    @PutMapping("/{orderId}/cancel")
    public ResponseEntity<OrderEntityDTO> cancelOrder(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderEntityService.cancelOrder(orderId));
    }

    @GetMapping("/getOrder/{orderId}")
    public ResponseEntity<OrderEntityDTO> findById(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderEntityService.findById(orderId));
    }

    @GetMapping("/getOrderCustomer")
    public List<GetOrderCustomer> getOrderAndCustomer() {
        return orderEntityService.getOrderAndCustomer();
    }

}
