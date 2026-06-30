package com.ams.user_service.service;

import com.ams.user_service.dto.AuthResponse;
import com.ams.user_service.dto.UserDto;
import jakarta.transaction.SystemException;

public interface AuthService {

    public AuthResponse login (String email, String password);
    public AuthResponse signup (UserDto request) throws SystemException;
}
