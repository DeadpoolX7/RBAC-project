package com.rbac.learn.service;

import com.rbac.learn.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(User user);                           // create user (hashed password expected to be encoded inside impl)
    Optional<User> findById(Long id);
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    List<User> findAll();
    User updateUser(Long id, User updated);               // partial update allowed
    void deleteUser(Long id);

    // role & permission management
    User assignRole(Long userId, String roleName);
    User revokeRole(Long userId, String roleName);

    // password management
    void changePassword(Long userId, String currentRawPassword, String newRawPassword);

    // utility
    Optional<User> findByUsernameOrEmail(String usernameOrEmail);
}
