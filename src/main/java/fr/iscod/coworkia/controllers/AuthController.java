package fr.iscod.coworkia.controllers;

import fr.iscod.coworkia.dtos.responses.LoginResponse;
import fr.iscod.coworkia.services.JwtService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public String login(Authentication authentication) {
        return jwtService.generateToken(authentication);
    }

    @GetMapping("/user")
    public LoginResponse authUser(Authentication authentication) {
        List<String> roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .map(role -> role.replaceFirst("^ROLE_", ""))
                .toList();
        return new LoginResponse(authentication.getName(), roles);
    }
}
