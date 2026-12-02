package com.e_com.e_com.app.dto;

import lombok.Data;

@Data
public class UserRequestDto {
    private String firstname;
    private String lastname;
    private String email;
    private String password;
    private String phone;
    private AddressDTO address;
}
