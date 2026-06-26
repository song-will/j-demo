package com.example.demo.cache;

import jakarta.annotation.PostConstruct;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

@Component
public class RedisCache {
    private final StringRedisTemplate redisTemplate;

    public RedisCache(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    private String stockKey(String productId) {
        return "stock:" + productId;
    }

    @PostConstruct
    public void initStock() {
        initIfAbsent("1", "100");
        initIfAbsent("2", "200");
    }

    private void initIfAbsent(String productId, String stock) {
        String key = stockKey(productId);
        if (Boolean.FALSE.equals(redisTemplate.hasKey(key))) {
            redisTemplate.opsForValue().set(key, stock);
        }
    }

    public boolean checkStock(String productId, Integer count) {
        String value = redisTemplate.opsForValue().get(stockKey(productId));
        int stock = value == null ? 0 : Integer.parseInt(value);
        return stock >= count;
    }

    public void updateStock(String productId, Integer count) {
        String key = stockKey(productId);
        Long remain = redisTemplate.opsForValue().decrement(key, count);
        if (remain == null || remain < 0) {
            redisTemplate.opsForValue().increment(key, count);
            throw new RuntimeException("库存不足");
        }
    }
}
