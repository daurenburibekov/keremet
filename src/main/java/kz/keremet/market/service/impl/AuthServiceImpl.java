package kz.keremet.market.service.impl;

import kz.keremet.market.dto.LoginResponse;
import kz.keremet.market.dto.UserDto;
import kz.keremet.market.dto.UserShortDto;
import kz.keremet.market.exception.CustomException;
import kz.keremet.market.jwt.JwtService;
import kz.keremet.market.mapper.UserMapper;
import kz.keremet.market.model.user.User;
import kz.keremet.market.repo.UserRepository;
import kz.keremet.market.service.AuthService;
import kz.keremet.market.service.UserService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final UserMapper userMapper;
    private final JwtService jwtService;
    private final UserService userService;

    @Override
    @Transactional
    public User signup(UserDto userDto) {

        if (userRepository.existsByUsername(userDto.getUsername())) {
            throw new CustomException("Такой Юзернейм найден!", HttpStatus.BAD_REQUEST);
        }

        User user = userMapper.toDomain(userDto);
        validatePassword(userDto.getPassword());
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    @Override
    public LoginResponse authenticate(UserShortDto userShortDto) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    userShortDto.getUsername(),
                    userShortDto.getPassword()));
        } catch (BadCredentialsException e) {
            throw new CustomException("Логин или пароль неправильный!", HttpStatus.BAD_REQUEST);
        }

        UserDetails userDetails = userService
                .userDetailsService()
                .loadUserByUsername(userShortDto.getUsername());
        User user = userService.findByUsername(userDetails.getUsername());

        Map<String, Object> jwt = jwtService.generateToken(userDetails);
        return LoginResponse.builder()
                .token((String) jwt.get("accessToken"))
                .refreshToken((String) jwt.get("refreshToken"))
                .expiresIn((Long) jwt.get("accessExpiresIn"))
                .refreshExpiresIn((Long) jwt.get("refreshExpiresIn"))
                .expiresInDate(new Date((Long) jwt.get("accessExpiresIn")))
                .refreshExpiresInDate(new Date((Long) jwt.get("refreshExpiresIn")))
                .userDto(userMapper.toDto(user))
                .build();
    }

    @Override
    public LoginResponse refresh(String refreshToken) {
        String username = jwtService.extractUserName(refreshToken);
        UserDetails userDetails = userService
                .userDetailsService()
                .loadUserByUsername(username);
        User user = userService.findByUsername(userDetails.getUsername());

        if (jwtService.isTokenValid(refreshToken, userDetails)) {
            Map<String, Object> jwt = jwtService.generateToken(userDetails);
            return LoginResponse.builder()
                    .token((String) jwt.get("accessToken"))
                    .refreshToken((String) jwt.get("refreshToken"))
                    .expiresIn((Long) jwt.get("accessExpiresIn"))
                    .refreshExpiresIn((Long) jwt.get("refreshExpiresIn"))
                    .expiresInDate(new Date((Long) jwt.get("accessExpiresIn")))
                    .refreshExpiresInDate(new Date((Long) jwt.get("refreshExpiresIn")))
                    .userDto(userMapper.toDto(user))
                    .build();
        } else {
            throw new CustomException("Токен не валидный!", HttpStatus.BAD_REQUEST);
        }
    }

    public void validatePassword(String password) {
        int minLength = 8;
        if (Objects.isNull(password))
            throw new CustomException("Пароль пустой", HttpStatus.BAD_REQUEST);
        if (password.length() < minLength)
            throw new CustomException("Длина не совпадает", HttpStatus.BAD_REQUEST);
//        if (!password.matches(".*[A-Z].*"))
//            throw new CustomException(messageSource.getMessage(INVALID_PASSWORD_CAPITAL_LETTER, null, LocaleContextHolder.getLocale()), HttpStatus.BAD_REQUEST);
//        if (!password.matches(".*\\d.*"))
//            throw new CustomException(messageSource.getMessage(INVALID_PASSWORD_DIGIT, null, LocaleContextHolder.getLocale()), HttpStatus.BAD_REQUEST);
//        if (!password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*"))
//            throw new CustomException(messageSource.getMessage(INVALID_PASSWORD_SPEC_SYMBOL, null, LocaleContextHolder.getLocale()), HttpStatus.BAD_REQUEST);
    }
}
