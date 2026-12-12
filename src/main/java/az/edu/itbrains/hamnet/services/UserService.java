package az.edu.itbrains.hamnet.services;

import az.edu.itbrains.hamnet.dtos.auth.RegisterDto;
import az.edu.itbrains.hamnet.models.User;

public interface UserService {
    void register(RegisterDto registerDto);
    User getUserByEmail(String email);

}
