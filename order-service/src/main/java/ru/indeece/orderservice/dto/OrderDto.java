package ru.indeece.orderservice.dto;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class OrderDto {
    private Long user_id;
    private String description;
    private boolean hasBeenSent;
    private String destination_latitude;
    private String destination_longitude;
}
