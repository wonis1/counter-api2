package com.example.counter.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class CounterService {
    private final StringRedisTemplate stringRedisTemplate;
    private static final String COUNTER_KEY = "visit:count";

    public CounterService(StringRedisTemplate stringRedisTemplate) {
        this.stringRedisTemplate = stringRedisTemplate;
    }

    public Long increment() {
        return stringRedisTemplate.opsForValue().increment(COUNTER_KEY);
    }

    public Long getCount() {
        String count = stringRedisTemplate.opsForValue().get(COUNTER_KEY);
        return count == null ? 0L : Long.parseLong(count);
    }
}