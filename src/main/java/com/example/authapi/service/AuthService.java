package com.example.authapi.service;

import com.example.authapi.dto.LoginRequest;
import com.example.authapi.dto.RegisterRequest;
import com.example.authapi.dto.UserResponse;
import com.example.authapi.entity.User;
import com.example.authapi.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository repository, PasswordEncoder passwordEncoder){
        this.repository = repository;
        this.passwordEncoder =passwordEncoder;
    }


    public UserResponse register(RegisterRequest req){
        if(repository.existsByEmail(req.email())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already Registered");
        }
        else{
            User user = new User();
            user.setName(req.name());
            user.setEmail(req.email());
            user.setPassword(passwordEncoder.encode(req.password()));
            User saved = repository.save(user);
            return new UserResponse(saved.getId(),saved.getName(),saved.getEmail());
        }

    }

    public UserResponse login(LoginRequest req){

        Optional<User> optionalUser = repository.findByEmail(req.email());

        if(optionalUser.isEmpty()){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or Password");
        }

        User user = optionalUser.get();

        if(!passwordEncoder.matches(req.password(), user.getPassword())){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid Email or Password");
        }

        return new UserResponse(user.getId(),user.getName(),user.getEmail());
    }
    public UserResponse getUser(Long id){
        Optional<User> optionalUser = repository.findById(id);
        if(optionalUser.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"User Not Found");
        }else{
            User u = optionalUser.get();
            return (new UserResponse(u.getId(), u.getName(), u.getEmail()));
        }
    }


}
