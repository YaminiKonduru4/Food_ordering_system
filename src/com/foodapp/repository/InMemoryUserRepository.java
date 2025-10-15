package com.foodapp.repository;
import com.foodapp.model.User;
import java.util.*; import java.util.concurrent.ConcurrentHashMap;
public class InMemoryUserRepository {
    private final Map<String, User> store = new ConcurrentHashMap<>();
    public void save(User u){
        store.put(u.getId(), u);
    }
    public Optional<User> findById(String id){
        return Optional.ofNullable(store.get(id));
    }
    public Optional<User> findByEmail(String email){
        return store.values().stream().filter(u->u.getEmail().equals(email)).findFirst();
    }
    public List<User> findAll(){
        return new ArrayList<>(store.values());
    }
}
