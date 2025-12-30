package com.expense.tracker.user.mapper;

import com.expense.tracker.user.dto.LoginResponse;
import com.expense.tracker.user.dto.RegisterRequest;
import com.expense.tracker.user.dto.RoleDTO;
import com.expense.tracker.user.entity.UserEntity;

import java.util.Date;
import java.util.Set;

public class UserMapper {
    public static UserEntity mapToUser(RegisterRequest req, String encodedPassword) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUsername(req.getUsername());
        userEntity.setPassword(encodedPassword);
        userEntity.setFullName(req.getFullName());
        userEntity.setEmail(req.getEmail());
        userEntity.setActive('Y');

        return userEntity;
    }

    public static LoginResponse mapToLoginResponse(String token, Date expiryTime, String username, String email,
                                                   Set<RoleDTO> roleDTOSet) {
        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken(token);
        loginResponse.setExpiresIn(expiryTime);
        loginResponse.setUsername(username);
        loginResponse.setEmail(email);
        loginResponse.setRoles(roleDTOSet);

        return loginResponse;
    }
}
