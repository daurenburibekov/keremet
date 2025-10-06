package kz.keremet.market.mapper;

import kz.keremet.market.dto.UserDto;
import kz.keremet.market.model.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.Set;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    User toDomain(UserDto userDto);

    UserDto toDto(User user);
}
