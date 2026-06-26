package com.example.demo.service;

import java.util.UUID;
import org.springframework.stereotype.Service;
import com.example.demo.repository.OrderRepository;
import com.example.demo.cache.RedisCache;
import com.example.demo.dto.OrderCreateDTO;
import com.example.demo.entity.Order;
import com.example.demo.vo.OrderVO;
import com.example.demo.common.BusinessException;
import com.example.demo.mq.OrderMQProducer;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final RedisCache redisCache;
    private final OrderMQProducer orderMQProducer;

    public OrderService(OrderRepository orderRepository, RedisCache redisCache, OrderMQProducer orderMQProducer) {
        this.orderRepository = orderRepository;
        this.redisCache = redisCache;
        this.orderMQProducer = orderMQProducer;
    }

    public OrderVO createOrder(OrderCreateDTO orderCreateDTO) {
        if (!redisCache.checkStock(orderCreateDTO.getProductId(), orderCreateDTO.getCount())) {
            throw new BusinessException(400, "库存不足");
        }
        redisCache.updateStock(orderCreateDTO.getProductId(), orderCreateDTO.getCount());
        Order order = new Order();
        order.setProductId(orderCreateDTO.getProductId());
        order.setCount(orderCreateDTO.getCount());
        order.setStatus("SUCCESS");
        order.setId(UUID.randomUUID().toString());
        Order savedOrder = orderRepository.save(order);
        orderMQProducer.send("order_created:" + savedOrder.getId());
        return new OrderVO(savedOrder.getId(), savedOrder.getProductId(), savedOrder.getCount(), savedOrder.getStatus());
    }

    public OrderVO getOrder(String id) {
        Order order = orderRepository.findById(id).orElse(null);
        if (order == null) {
            throw new BusinessException(404, "订单不存在");
        }
        return new OrderVO(order.getId(), order.getProductId(), order.getCount(), order.getStatus());
    }
}
