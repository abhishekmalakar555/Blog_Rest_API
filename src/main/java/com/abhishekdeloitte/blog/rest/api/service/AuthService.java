package com.abhishekdeloitte.blog.rest.api.service;

import com.abhishekdeloitte.blog.rest.api.payload.LoginDto;
import com.abhishekdeloitte.blog.rest.api.payload.RegisterDto;

public interface AuthService {
    String login(LoginDto loginDto);
    String register(RegisterDto registerDto);
}
