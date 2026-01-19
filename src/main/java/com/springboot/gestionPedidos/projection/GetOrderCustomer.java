package com.springboot.gestionPedidos.projection;

import com.springboot.gestionPedidos.entity.OrderStatus;

import java.util.List;

public interface GetOrderCustomer {

    Long getId();
    String getName();
    String getLastName();
    Boolean getActive();
    OrderStatus getStatus();
}
