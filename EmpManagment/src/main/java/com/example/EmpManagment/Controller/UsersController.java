package com.example.EmpManagment.Controller;

import com.example.EmpManagment.Entity.Users;
import com.example.EmpManagment.Service.UsersService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UsersController {

    private final UsersService usersService;

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

    // ================== Get all users (Admin only) ==================
    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Users> getAllUsers() {
        return usersService.getAllUsers();
    }

    // ================== Add user (Admin/HR) ==================
    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN') or hasRole('HR')")
    public Users addUser(@RequestParam String username,
                         @RequestParam String password) {
        return usersService.addUser(username, password);
    }

    // ================== Update username (Authenticated user) ==================
    @PutMapping("/update")
    @PreAuthorize("isAuthenticated()")
    public Users updateUsername(@RequestParam Long userId,
                                @RequestParam String newUsername) {
        return usersService.updateUsername(userId, newUsername);
    }

    // ================== Delete user (Admin/HR) ==================
    @DeleteMapping("/delete")
    @PreAuthorize("hasRole('ADMIN') or hasRole('HR')")
    public void deleteUser(@RequestParam Long userId) {
        usersService.deleteUser(userId);
    }
}
