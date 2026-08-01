package com.bookstore.service;

import com.bookstore.dto.UserDto;
import com.bookstore.entity.User;

import java.util.List;

public interface UserService {
    void saveUser(UserDto userDto);
    User findUserByEmail(String email);
    List<UserDto> findAllUsers();
    List<User> getAllUserEntities();
    User getUserById(Long id);
    void deleteUserById(Long id);
    void toggleUserRole(Long id);
}
