package com.foodapp.service;
import com.foodapp.repository.InMemoryUserRepository;
import com.foodapp.model.User;
import java.util.UUID;
public class AuthService {
    private final InMemoryUserRepository repo;
    public AuthService(InMemoryUserRepository repo){
        this.repo = repo;
    }
    public User register(String name, String email){
        String id = "USER-"+UUID.randomUUID().toString().substring(0,8);
        User u = new User(id,name,email); repo.save(u);
        return u;
    }
    public User findByEmail(String email){
        return repo.findByEmail(email).orElseThrow(()->new RuntimeException("No user"));
    }
}
