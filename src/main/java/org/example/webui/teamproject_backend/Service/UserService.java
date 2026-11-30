package org.example.webui.teamproject_backend.Service;

import org.example.webui.teamproject_backend.Entity.User;
import org.example.webui.teamproject_backend.Repository.UserRepository;
import org.example.webui.teamproject_backend.dto.UserRequestDto;
import org.example.webui.teamproject_backend.dto.UserResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    private UserResponseDto convertToDto(User user){
        UserResponseDto dto = new UserResponseDto();

        dto.setUserId(user.getUserId());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        return dto;
    }
    public List<UserResponseDto> findAll(){
        return userRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    public UserResponseDto findById(Long userId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));
        return convertToDto(user);
    }

    public UserResponseDto save(UserRequestDto dto){
        User user = new User();

        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());

        User saveUser = userRepository.save(user);
        return convertToDto(saveUser);
    }

    public void delete(Long userId){
        userRepository.deleteById(userId);
    }




}
