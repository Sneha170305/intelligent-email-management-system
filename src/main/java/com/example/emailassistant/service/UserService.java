package com.example.emailassistant.service;
import org.springframework.stereotype.Service;
import com.example.emailassistant.repository.UserRepository;
import com.example.emailassistant.entity.User;
import com.example.emailassistant.exception.ResourceNotFoundException;
import com.example.emailassistant.repository.EmailRepository;
import org.springframework.transaction.annotation.Transactional;
import com.example.emailassistant.dto.UserRequestDTO;
import com.example.emailassistant.dto.UserResponseDTO;
import com.example.emailassistant.exception.DuplicateEmailException;
import java.util.Set;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.example.emailassistant.util.PaginationUtil;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final EmailRepository emailRepository;

    public UserService(UserRepository userRepository, EmailRepository emailRepository) {
        this.userRepository = userRepository;
        this.emailRepository = emailRepository;
    }
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("name", "email", "id");


    private UserResponseDTO mapToResponseDTO(User user) {
        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail());
    }
    public UserResponseDTO saveUser(UserRequestDTO request){
        if(userRepository.existsByEmail(request.getEmail())){
            throw new DuplicateEmailException("Email already exists: " );
        }
        User user=new User(
            request.getName(),
            request.getEmail()
        );

        User savedUser=userRepository.save(user);
        return mapToResponseDTO(savedUser);
    }
    public Page<UserResponseDTO> getAllUsers(int page, int size, String sortBy, String sortDir ){
        Pageable pageable = PaginationUtil.createPageable(
            page, size, sortBy, sortDir,
            ALLOWED_SORT_FIELDS);
        return userRepository.findAll(pageable)
                .map(this::mapToResponseDTO);
    }

    public UserResponseDTO getUserResponseById(Long id){
        User user=getUserById(id);
        return mapToResponseDTO(user);
    }

    public User getUserById(Long id){//this method is kept bcoz it is used by deleteUser method & can also be used by other services like above
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
    }

    public UserResponseDTO updateUser(Long id, UserRequestDTO request){
        User existingUser=getUserById(id); 
        if(userRepository.existsByEmailAndIdNot(request.getEmail(), id)){
            throw new DuplicateEmailException("Email already exists: " );
        }
        existingUser.setName(request.getName());
        existingUser.setEmail(request.getEmail());
        User updatedUser=userRepository.save(existingUser);
        return mapToResponseDTO(updatedUser);
    }
    @Transactional
    public void deleteUser(Long id){
        User user=getUserById(id);
        emailRepository.deleteByUserId(id);
        userRepository.delete(user);
    }
    
}
