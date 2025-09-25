package com.ayman.NTP.services;

import com.ayman.NTP.exception.DuplicateUserException;
import com.ayman.NTP.exception.UserNotFoundException;
import com.ayman.NTP.mappers.UserMapper;
import com.ayman.NTP.model.entities.Roles;
import com.ayman.NTP.model.entities.User;
import com.ayman.NTP.model.entities.dtos.RegisterUserRequest;
import com.ayman.NTP.model.entities.dtos.UserDto;
import com.ayman.NTP.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.UUID;

@Service
@AllArgsConstructor
public class UserService
{
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    public Iterable<UserDto> findAllUsers()
    {//default sort behaviour
        return userRepository
                .findAll()
                .stream()
                .map(userMapper::toDto)
                .toList();
    }
    public UserDto getUser(UUID userId)
    {
        User user = userRepository.findById(userId).orElseThrow(UserNotFoundException::new);
        return userMapper.toDto(user);
    }
    public UserDto registerUser(RegisterUserRequest request)
    {
        if (userRepository.findByPhoneNumber(request.getPhoneNumber()).isPresent())
            throw new DuplicateUserException();
        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Roles.USER);
        userRepository.save(user);
        return userMapper.toDto(user);
    }
    @Transactional
    public void deleteUser ( UUID userId)
    {
        var user = userRepository.findById(userId).orElseThrow(UserNotFoundException::new);
        userRepository.delete(user);
    }

}
