package ru.explor4r.services;

import ru.explor4r.dto.UserRegistrationDto;

public interface AuthService {
    void register(UserRegistrationDto registrationDTO);
}
