package com.ethernos.order.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
//@Data

public class User {
    @Id
    @GeneratedValue (strategy =  GenerationType.IDENTITY)
    private Long userId;
    private String name;



    @OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonManagedReference
    private List<Order> orders = new ArrayList<>();

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
        for(Order ordersDetails:orders){
            ordersDetails.setUser(this);
        }
    }



}
