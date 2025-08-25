package com.telusko.springbootredis.dao;

import com.telusko.springbootredis.entity.User;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class UserDao {

    private RedisTemplate<String, Object> redisTemplate;
    private static final String KEY = "USER";

    public UserDao(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public String save(User user) {

        redisTemplate.opsForHash().put(KEY, user.getUserId(), user);
        return "user save success";
    }

    //get a single user
    public User getUser(String userId) {
        return (User) redisTemplate.opsForHash().get(KEY, userId);

    }

    //findAll
    public Map<Object, Object> getUsers() {
        return redisTemplate.opsForHash().entries(KEY);
    }


    //delete a single user from redis db
    public void delete(String userId) {
        redisTemplate.opsForHash().delete(KEY, userId);
    }


    //updating a user
    public User updateUser(User user, String userId) {
        String userKey = KEY + ":" + userId;  // e.g., "users:123"

        // Check if user exists first
        if (!redisTemplate.hasKey(userKey)) {
            throw new RuntimeException("User not found with ID: " + userId);
        }

        // Replace entire user object
        redisTemplate.opsForValue().set(userKey, user);
        return user;
    }
}
