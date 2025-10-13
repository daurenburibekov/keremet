package kz.keremet.market.constants;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ErrorConstants {

    public static final String NOT_FOUND = "not.found";
    public static final String NAME_EMPTY = "name.empty";
    public static final String NAME_EXIST = "name.exist";
}
