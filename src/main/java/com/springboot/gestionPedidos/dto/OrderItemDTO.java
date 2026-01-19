package com.springboot.gestionPedidos.dto;

public class OrderItemDTO {

    private final Long id;
    private final OrderEntityDTO orderDTO;
    private final ProductDTO productDTO;
    private final Integer quantity;
    private final Double unitPrice;

    public OrderItemDTO(Long id, OrderEntityDTO orderDTO, ProductDTO productDTO, Integer quantity, Double unitPrice) {
        this.id = id;
        this.orderDTO = orderDTO;
        this.productDTO = productDTO;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public Long getId() {return id;}

    public OrderEntityDTO getOrderDTO() {
        return orderDTO;
    }

    public ProductDTO getProductDTO() {
        return productDTO;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

}
