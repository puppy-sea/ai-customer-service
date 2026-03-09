package com.aics.backend.service;

import com.aics.backend.dto.AuthLoginResponse;

public interface UserService {

    AuthLoginResponse login(String username, String password);
}
