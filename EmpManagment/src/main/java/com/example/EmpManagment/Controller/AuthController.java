package com.example.EmpManagment.Controller;

import com.example.EmpManagment.Entity.Users;
import com.example.EmpManagment.Service.AuthService;
import com.example.EmpManagment.auth.CustomUserDetailsService;
import com.example.EmpManagment.auth.JwtUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    public AuthController(AuthService authService,
                          AuthenticationManager authenticationManager,
                          CustomUserDetailsService userDetailsService,
                          JwtUtil jwtUtil) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
    }

    // ================= SIGNUP =================
    @PostMapping("/signup")
    public Users signup(@RequestBody Map<String, String> body) {
        return authService.signUp(body.get("userName"), body.get("password"));
    }

    // ================= LOGIN =================
    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(username);

        return jwtUtil.generateToken(userDetails.getUsername());
    }

    // ================= CHANGE USERNAME =================
    @PutMapping("/change-username")
    public Users changeUsername(@RequestParam Long userId,
                                @RequestParam String newUsername) {
        return authService.changeUsername(userId, newUsername);
    }

    @PutMapping("/assign-roles")
    @PreAuthorize("hasRole('HR')")
    public Users assignRoles(@RequestBody Map<String, Object> body) {
        Long userId = Long.valueOf(body.get("userId").toString());
        List<String> roles = (List<String>) body.get("roles");

        return authService.assignRoles(userId, roles);
    }

}
