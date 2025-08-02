package ru.indeece.orderservice.mapper;

import org.mapstruct.Mapper;
import ru.indeece.orderservice.dto.OrderDto;
import ru.indeece.orderservice.model.Order;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderDto orderDto(Order order);
    Order orderDto(OrderDto orderDto);
}