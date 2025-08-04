package com.ethernos.order.Service;

import com.ethernos.order.Entity.Order;
import com.ethernos.order.Repository.OrderRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor

public class OrderService {

    private final OrderRepo orderRepo;

    public List<Order> getAll(){
        return orderRepo.findAll();
    }

    public Order saveOrder(Order order){
        return orderRepo.save(order);
    }

    public Optional<Order> getById(Long id){
        return orderRepo.findById(id);
    }

    public void deleteOrder(Long id){
        orderRepo.deleteById(id);
    }

}
