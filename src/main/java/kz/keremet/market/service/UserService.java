package kz.keremet.market.service;

import kz.keremet.market.model.User;
import org.springframework.security.core.userdetails.UserDetailsService;


public interface UserService {

    UserDetailsService userDetailsService();

    User findByUsername(String accountName);

}