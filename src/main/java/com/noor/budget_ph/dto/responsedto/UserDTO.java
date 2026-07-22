package com.noor.budget_ph.dto.responsedto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserDTO {

    private String username;

    private String name;

    private String emailAddress;

}
