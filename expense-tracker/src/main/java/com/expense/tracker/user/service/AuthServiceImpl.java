package com.expense.tracker.user.service;

import com.expense.tracker.builder.ResponseMsg;
import com.expense.tracker.constant.MsgConstant;
import com.expense.tracker.dto.ServerResponse;
import com.expense.tracker.exception.InvalidDataException;
import com.expense.tracker.security.AuthenticationUtil;
import com.expense.tracker.security.util.JwtUtil;
import com.expense.tracker.user.dto.LoginRequest;
import com.expense.tracker.user.dto.LoginResponse;
import com.expense.tracker.user.dto.RegisterRequest;
import com.expense.tracker.user.dto.RoleDTO;
import com.expense.tracker.user.entity.RoleEntity;
import com.expense.tracker.user.entity.UserEntity;
import com.expense.tracker.user.mapper.UserMapper;
import com.expense.tracker.user.repository.RoleRepository;
import com.expense.tracker.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Override
    public ServerResponse register(RegisterRequest req) {

        if (userRepository.findByUsername(req.username).isPresent()) {
            throw new InvalidDataException(MsgConstant.User.USER_ALREADY_EXISTS);
        }

        String encodedPassword = passwordEncoder.encode(req.password);
        UserEntity user = UserMapper.mapToUser(req, encodedPassword);

        String roleName = "USER";
        Optional<RoleEntity> role = roleRepository.findByName(roleName);
        if (role.isEmpty()) {
            throw new InvalidDataException(MsgConstant.Exception.USER_ROLE_NOT_FOUND);
        }
        Set<RoleEntity> userRoles = Set.of(role.get());
        user.setRoles(userRoles);

        userRepository.save(user);

        return ResponseMsg.success(MsgConstant.User.REGISTERED);
    }

    public ServerResponse login(LoginRequest req) {
        Optional<UserEntity> optionalUser = userRepository.findByUsername(req.getUsername());

        if (optionalUser.isEmpty()) {
            throw new InvalidDataException(MsgConstant.User.INVALID_CREDENTIALS);
        }

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));

        UserEntity user = optionalUser.get();

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new InvalidDataException(MsgConstant.User.INVALID_CREDENTIALS);
        }
        String token = jwtUtil.generateToken(req.getUsername());
        Date expiryTime = jwtUtil.generateExpiryTime();

        Set<RoleDTO> roleDTOSet = user.getRoles().stream()
                .map(RoleDTO::new)
                .collect(Collectors.toSet());

        LoginResponse res = UserMapper.mapToLoginResponse(token, expiryTime, user.getUsername(), user.getEmail(),
                roleDTOSet);

        return ResponseMsg.success(res, MsgConstant.Login.SUCCESS);
    }

    @Override
    public UserEntity getLoggedInUser() {
        String username = AuthenticationUtil.getCurrentUsername();

        Optional<UserEntity> optionalUser = userRepository.findByUsername(username);

        if (optionalUser.isEmpty()) {
            throw new InvalidDataException(MsgConstant.User.NOT_FOUND);
        }

        return optionalUser.get();
    }
}
