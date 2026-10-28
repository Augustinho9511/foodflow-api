package com.foodflow.service;

import com.foodflow.dto.user.UserRequestDTO;
import com.foodflow.dto.user.UserResponseDTO;
import com.foodflow.exception.BusinessException;
import com.foodflow.model.entity.User;
import com.foodflow.model.enums.UserRole;
import com.foodflow.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldFindUserByIdSuccessfully() {
        Long userId = 1L;
        User mockUser = new User();
        mockUser.setId(userId);
        mockUser.setName("Pedro");
        mockUser.setEmail("pedro@email.com");

        when(userRepository.findById(userId)).thenReturn(Optional.of(mockUser));

        UserResponseDTO result = userService.findUserById(userId);

        assertNotNull(result);
        assertEquals("Pedro", result.getName());
        assertEquals("pedro@email.com", result.getEmail());
        verify(userRepository, times(1)).findById(userId);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        Long userId = 99L;
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        BusinessException exception = assertThrows(BusinessException.class, () -> {
            userService.findUserById(userId);
        });

        assertEquals("User not found with ID: " + userId, exception.getMessage());
        verify(userRepository, times(1)).findById(userId);
    }

    @Test
    void shouldCreateUserSuccessfully() {
        UserRequestDTO requestDTO = new UserRequestDTO();
        requestDTO.setName("Pedro");
        requestDTO.setEmail("pedro@email.com");
        requestDTO.setPassword("123456");
        requestDTO.setRole(UserRole.ROLE_CUSTOMER);

        when(userRepository.existsByEmail(requestDTO.getEmail())).thenReturn(false);

        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User savedUser = invocation.getArgument(0);
            savedUser.setId(1L);
            return savedUser;
        });

        UserResponseDTO result = userService.createUser(requestDTO);

        assertNotNull(result);
        assertEquals("Pedro", result.getName());
        assertEquals("pedro@email.com", result.getEmail());

        verify(userRepository, times(1)).existsByEmail(requestDTO.getEmail());
        verify(userRepository, times(1)).save(any(User.class));
    }
}