package com.springboot.gestionPedidos.repository;

import com.springboot.gestionPedidos.entity.OrderEntity;
import com.springboot.gestionPedidos.projection.GetOrderCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderEntityRepository extends JpaRepository<OrderEntity, Long> {

    @Query("SELECT o.id AS id, o.status AS status, c.name AS name, c.lastName AS lastName, c.active AS active " +
            "FROM OrderEntity o " +
            "CROSS JOIN Customer c")
    List<GetOrderCustomer> getOrderAndCustomer();

}
