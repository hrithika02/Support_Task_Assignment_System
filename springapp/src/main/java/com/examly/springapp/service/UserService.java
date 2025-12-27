package com.examly.springapp.service;

import org.springframework.data.domain.Page;
import com.examly.springapp.model.User;
import java.util.List;

public interface UserService {
    User saveUser(User user);
    List<User> getAllUsers();
    User getUserById(Long id);
    User updateUser(User user);
    Page<User> getUsers(int pageNumber, int pageSize);
    List<User> getUsersByRole(String role);
}
