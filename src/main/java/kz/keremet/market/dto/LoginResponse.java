package kz.keremet.market.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginResponse {

    private String token;
    private String refreshToken;

    private long expiresIn;
    private long refreshExpiresIn;

    private Date expiresInDate;
    private Date refreshExpiresInDate;

    private UserDto userDto;
}
