package ru.indeece.orderservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.indeece.orderservice.dto.OrderDto;
import ru.indeece.orderservice.mapper.OrderMapper;
import ru.indeece.orderservice.model.Order;
import ru.indeece.orderservice.repository.OrderRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public Order saveOrder(OrderDto orderDto) {
        Order order = orderMapper.orderDto(orderDto);
        return orderRepository.save(order);
    }

    public OrderDto getOrderById(Long id) {
        return orderMapper.orderDto(orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found")));
    }

    public Order updateOrder(Long id, OrderDto orderDto) {
        Order order = orderMapper.orderDto(orderDto);
        order.setOrder_id(id);
        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found");
        }
        orderRepository.deleteById(id);
    }

    public List<OrderDto> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(orderMapper::orderDto)
                .toList();
    }
}
