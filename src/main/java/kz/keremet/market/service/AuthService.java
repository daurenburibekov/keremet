package kz.keremet.market.service;

import kz.keremet.market.dto.LoginResponse;
import kz.keremet.market.dto.UserDto;
import kz.keremet.market.dto.UserShortDto;
import kz.keremet.market.model.user.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AuthService {

    User signup(UserDto userDto);

    LoginResponse authenticate(UserShortDto userDto);

    LoginResponse refresh(String refreshToken);

}