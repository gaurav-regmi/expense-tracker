package com.expense.tracker.user.service;

import com.expense.tracker.dto.ServerResponse;
import com.expense.tracker.user.dto.LoginRequest;
import com.expense.tracker.user.dto.RegisterRequest;
import com.expense.tracker.user.entity.UserEntity;

public interface AuthService {

    ServerResponse register(RegisterRequest req);

    ServerResponse login(LoginRequest req);

    UserEntity getLoggedInUser();
}
