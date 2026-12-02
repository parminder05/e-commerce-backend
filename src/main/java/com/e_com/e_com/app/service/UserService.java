
package com.e_com.e_com.app.service;

import com.e_com.e_com.app.dto.AddressDTO;
import com.e_com.e_com.app.dto.UserRequestDto;
import com.e_com.e_com.app.dto.UserResponseDto;

import com.e_com.e_com.app.entity.Address;
import com.e_com.e_com.app.entity.User;

import com.e_com.e_com.app.repositories.UserRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // CREATE USER
    public UserResponseDto createUser(UserRequestDto userDto) {

        User user = new User();

        user.setFirstname(userDto.getFirstname());
        user.setLastname(userDto.getLastname());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setPhone(userDto.getPhone());

        if (userDto.getAddress() != null) {
            user.setAddress(mapToAddress(userDto.getAddress()));
        }

        User savedUser = userRepository.save(user);

        return mapToUserResponseDto(savedUser);
    }

    // GET ALL USERS
    public List<UserResponseDto> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToUserResponseDto)
                .collect(Collectors.toList());
    }

    // GET USER BY ID
    public Optional<UserResponseDto> getUserById(Long id) {

        return userRepository.findById(id)
                .map(this::mapToUserResponseDto);
    }

    // UPDATE USER
    public Optional<UserResponseDto> updateUser(
            Long id, UserRequestDto userDto) {

        return userRepository.findById(id)
                .map(user -> {

                    user.setFirstname(userDto.getFirstname());
                    user.setLastname(userDto.getLastname());
                    user.setEmail(userDto.getEmail());
                    user.setPassword(userDto.getPassword());
                    user.setPhone(userDto.getPhone());

                    if (userDto.getAddress() != null) {

                        if (user.getAddress() == null) {
                            user.setAddress(
                                    mapToAddress(userDto.getAddress()));
                        } else {
                            updateAddress(
                                    user.getAddress(),
                                    userDto.getAddress());
                        }
                    }

                    User updatedUser = userRepository.save(user);

                    return mapToUserResponseDto(updatedUser);
                });
    }

    // DELETE USER
    public boolean deleteUser(Long id) {

        Optional<User> user = userRepository.findById(id);

        if (user.isPresent()) {

            userRepository.delete(user.get());

            return true;
        }

        return false;
    }

    // DTO TO ADDRESS ENTITY MAPPING
    private Address mapToAddress(AddressDTO addressDTO) {

        Address address = new Address();

        address.setStreet(addressDTO.getStreet());
        address.setCity(addressDTO.getCity());
        address.setState(addressDTO.getState());
        address.setCountry(addressDTO.getCountry());
        address.setZipcode(addressDTO.getZipcode());

        return address;
    }

    // UPDATE EXISTING ADDRESS
    private void updateAddress(
            Address address, AddressDTO addressDTO) {

        address.setStreet(addressDTO.getStreet());
        address.setCity(addressDTO.getCity());
        address.setState(addressDTO.getState());
        address.setCountry(addressDTO.getCountry());
        address.setZipcode(addressDTO.getZipcode());
    }

    // USER ENTITY TO RESPONSE DTO MAPPING
    private UserResponseDto mapToUserResponseDto(User user) {

        UserResponseDto responseDto = new UserResponseDto();

        responseDto.setId(String.valueOf(user.getId()));
        responseDto.setFirstname(user.getFirstname());
        responseDto.setLastname(user.getLastname());
        responseDto.setEmail(user.getEmail());
        responseDto.setPhone(user.getPhone());
        responseDto.setRole(user.getRole());

        if (user.getAddress() != null) {

            AddressDTO addressDTO = new AddressDTO();

            addressDTO.setStreet(user.getAddress().getStreet());
            addressDTO.setCity(user.getAddress().getCity());
            addressDTO.setState(user.getAddress().getState());
            addressDTO.setCountry(user.getAddress().getCountry());
            addressDTO.setZipcode(user.getAddress().getZipcode());

            responseDto.setAddress(addressDTO);
        }

        return responseDto;
    }
}
