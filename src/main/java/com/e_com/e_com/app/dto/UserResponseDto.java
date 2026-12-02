package com.e_com.e_com.app.dto;
import com.e_com.e_com.app.entity.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;



@Data

public class UserResponseDto {
    private String id;
    private String firstname;
    private String lastname;
    private String email;
    private String phone;
    private UserRole role;
    private AddressDTO address;
}
