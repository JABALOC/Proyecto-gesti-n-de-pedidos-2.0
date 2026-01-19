package com.springboot.gestionPedidos.mapper;

import com.springboot.gestionPedidos.dto.CustomerDTO;
import com.springboot.gestionPedidos.dto.OrderEntityDTO;
import com.springboot.gestionPedidos.dto.OrderItemDTO;
import com.springboot.gestionPedidos.entity.Customer;
import com.springboot.gestionPedidos.entity.OrderEntity;
import com.springboot.gestionPedidos.entity.OrderItem;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomerMapped {

    public CustomerDTO toDTO(Customer customer) {
        if(customer == null) {
            return null;
        }
        return new CustomerDTO(
                customer.getId(),
                customer.getName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getActive(),
                null

        );
    }

    public Customer toEntity(CustomerDTO dto) {
        if (dto == null) {
            return null;
        }
        Customer customer = new Customer();
        customer.setId(dto.getId());
        customer.setName(dto.getName());
        customer.setLastName(dto.getLastName());
        customer.setEmail(dto.getEmail());
        customer.setActive(dto.getActive());

        return customer;
    }
}
