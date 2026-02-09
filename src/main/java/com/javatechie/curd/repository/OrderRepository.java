package com.javatechie.curd.repository;

import com.javatechie.curd.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository  extends JpaRepository<Order,Integer> {

}
