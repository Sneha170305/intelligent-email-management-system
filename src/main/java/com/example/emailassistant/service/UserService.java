package com.example.emailassistant.service;
import org.springframework.stereotype.Service;
import com.example.emailassistant.repository.UserRepository;
import com.example.emailassistant.entity.User;
import java.util.Optional;
import java.util.List;

@Service
public class UserService {
    private final UserRepository repository;
    
    public UserService(UserRepository repository) {
        this.repository = repository;
    }
    public User saveUser(User user){
        return repository.save(user);
    }
    public List<User> getAllUsers(){
        return repository.findAll();
    }
    public Optional<User> getUserById(Long id){
        return repository.findById(id);
    }
    public User updateUser(Long id, User user){
        User existingUser=repository.findById(id)
                        .orElseThrow(() -> new RuntimeException("User not found"));
        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        return repository.save(existingUser);
    }
    public void deleteUser(Long id){
        repository.deleteById(id);
    }
    
}
