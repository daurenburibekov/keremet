package kz.keremet.market.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import kz.keremet.market.dto.LoginResponse;
import kz.keremet.market.dto.UserDto;
import kz.keremet.market.dto.UserShortDto;
import kz.keremet.market.mapper.UserMapper;
import kz.keremet.market.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Авторизация", description = "Методы для работы с Регистрацией и Авторизацией")
public class AuthController {

    private final AuthService authService;
    private final UserMapper userMapper;


    @PostMapping("/signup")
    @Operation(summary = "Метод для Регистрации")
    public ResponseEntity<UserDto> register(@RequestBody UserDto userDto) {
        return ResponseEntity.ok(userMapper.toDto(authService.signup(userDto)));
    }

    @PostMapping("/login")
    @Operation(summary = "Метод для Авторизации")
    public ResponseEntity<LoginResponse> authenticate(@RequestBody UserShortDto userDto) {
        return ResponseEntity.ok(authService.authenticate(userDto));
    }

    @PostMapping("/refresh")
    @Operation(summary = "Метод для Авторизации")
    public ResponseEntity<LoginResponse> refreshToken(@RequestParam(value = "refreshToken") String refreshToken) {
        return ResponseEntity.ok(authService.refresh(refreshToken));
    }
}