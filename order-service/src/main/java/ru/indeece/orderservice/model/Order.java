package ru.indeece.orderservice.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long order_id;
    @Column(name = "user_id")
    private Long user_id; // TODO - create User entity
    @Column(name = "description")
    private String description;
    @Column(name = "hasBeenSent")
    private boolean hasBeenSent; // TODO - create OrderStatus enum
    @Column(name = "destination_latitude")
    private String destination_latitude;
    @Column(name = "destination_longitude")
    private String destination_longitude;
}
