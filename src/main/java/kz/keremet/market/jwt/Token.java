package kz.keremet.market.jwt;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

@Getter
@ToString
public class Token extends UsernamePasswordAuthenticationToken {

    private final Long id;
    private final String username;

    @Builder
    public Token(Object principal, Object credentials, Collection<? extends GrantedAuthority> authorities,
                 Long id, String username) {
        super(principal, credentials, authorities);

        this.id = id;
        this.username = username;
    }

}
