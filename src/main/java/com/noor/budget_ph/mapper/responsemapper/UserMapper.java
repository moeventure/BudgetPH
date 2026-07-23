package com.noor.budget_ph.mapper.responsemapper;

import com.noor.budget_ph.dto.responsedto.UserDTO;
import com.noor.budget_ph.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDTO toDTO(User user);

    User toEntity(UserDTO dto);
}
