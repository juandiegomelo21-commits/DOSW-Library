package edu.eci.dosw.library.mapper;

import edu.eci.dosw.library.dto.UserRequestDTO;
import edu.eci.dosw.library.dto.UserResponseDTO;
import edu.eci.dosw.library.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toModel(UserRequestDTO dto) {
        User user = new User();
        user.setId(dto.getId());
        user.setName(dto.getName());
        return user;
    }

    public UserResponseDTO toDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        return dto;
    }
}