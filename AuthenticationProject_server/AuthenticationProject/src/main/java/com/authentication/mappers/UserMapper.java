package com.authentication.mappers;

import com.authentication.dtos.UserRegistrationDto;
import com.authentication.dtos.UserResponseDto;
import com.authentication.models.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserRegistrationDto dto) {
        if (dto == null) return null;

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword()); // Will be encoded in service
        user.setRole(dto.getRole());
        return user;
    }

    public UserResponseDto toResponseDto(User user) {
        if (user == null) return null;

        return new UserResponseDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                user.getCreatedAt()
        );
    }
}
