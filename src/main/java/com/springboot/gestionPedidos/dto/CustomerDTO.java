package com.springboot.gestionPedidos.dto;

import java.util.List;

public class CustomerDTO {

    private final Long id;
    private final String name;
    private final String lastName;
    private final String email;
    private final Boolean active;

    private final List<OrderEntityDTO> orders;

    public CustomerDTO(Long id, String name, String lastName, String email, boolean active, List<OrderEntityDTO> orders) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.active = active;
        this.orders = orders;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public Boolean getActive() {
        return active;
    }

    public List<OrderEntityDTO> getOrders() {
        return orders;
    }
}
