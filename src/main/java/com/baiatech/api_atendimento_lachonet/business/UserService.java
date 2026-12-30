package com.baiatech.api_atendimento_lachonet.business;

import com.baiatech.api_atendimento_lachonet.infrastructure.entities.User;
import com.baiatech.api_atendimento_lachonet.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Service;


@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void saveUser(User user){
      userRepository.saveAndFlush(user);
    }

    public User findByEmail(String email){
        return userRepository.findByEmail(email).orElseThrow(
                ()  -> new RuntimeException("Email not found!")
        );
    }


    public void deleteByEmail(String email){
        userRepository.deleteByEmail(email);
    }

    public void updateUserForId(Long id, User user) {
        User userEntity = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        if (user.getEmail() != null) userEntity.setEmail(user.getEmail());
        if (user.getUsername() != null) userEntity.setUsername(user.getUsername());
        if (user.getPassword() != null) userEntity.setPassword(user.getPassword());

        userRepository.save(userEntity);
    }


}
