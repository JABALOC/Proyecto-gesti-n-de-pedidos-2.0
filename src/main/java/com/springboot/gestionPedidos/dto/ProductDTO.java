package com.springboot.gestionPedidos.dto;

public class ProductDTO {

    private final Long id;
    private final String name;
    private final Double price;
    private final Integer stock;
    private final Boolean active;

    public ProductDTO(Long id, String name, Double price, Integer stock, Boolean active) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public Integer getStock() {
        return stock;
    }

    public Boolean getActive() {
        return active;
    }

}

