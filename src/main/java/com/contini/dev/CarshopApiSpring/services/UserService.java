package com.contini.dev.CarshopApiSpring.services;

import com.contini.dev.CarshopApiSpring.models.User;
import com.contini.dev.CarshopApiSpring.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public User createOrUpdate(User user) {
        return repository.save(user);
    }

    public List<User> getAll() {
        return repository.findAll();
    }
    
    public Optional<User> findById(Long id) {
        return repository.findById(id);
    }
    
    public User updateUser(Long id, User userDetails) {
        return repository.findById(id)
                .map(user -> {
                    user.setUsername(userDetails.getUsername());
                    user.setPassword(userDetails.getPassword());
                    return repository.save(user);
                })
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }
    
    public void deleteById(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("User not found with id: " + id);
        }
    }
    
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }
}
