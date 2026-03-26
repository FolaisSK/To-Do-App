package org.fola.services;

import org.fola.data.models.User;
import org.fola.data.repositories.UserRepository;
import org.fola.dtos.requests.LoginRequest;
import org.fola.dtos.requests.SignUpRequest;
import org.fola.dtos.responses.SignUpResponse;
import org.fola.exceptions.InvalidPasswordException;
import org.fola.exceptions.UserDoesNotExistException;
import org.fola.utils.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    UserRepository userRepository;

    public SignUpResponse registerUser(SignUpRequest request){
        User user = Mapper.map(request);
        userRepository.save(user);
        return Mapper.map(user);
    }

    public String login(LoginRequest request){
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(()-> new UserDoesNotExistException("User not found"));
        if(!user.getPassword().equals(request.getPassword())) throw new InvalidPasswordException("Incorrect Email or Password");
        return user.getName() + " Welcome!";
    }
}
