package com.app.ecom.service;

import com.app.ecom.dto.AddressDTO;
import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.model.Address;
import com.app.ecom.model.User;
import com.app.ecom.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public Optional<UserResponse> fetchUser(Long id) {
        return userRepository.findById(id)
            .map(this::mapToUserResponse);
    }

    public List<UserResponse> fetchAllUsers() {
        return userRepository.findAll()
            .stream()
            .map(this::mapToUserResponse)
            .collect(Collectors.toList());
    }

    public void addUser(@NonNull UserRequest userRequest) {
        User user = new User();
        updateUserFromRequest(user, userRequest);
        userRepository.save(user);
    }

    public Optional<UserResponse> updateUser(Long id, UserRequest updatedUserRequest) {
        return userRepository.findById(id)
            .map((existingUser) -> {
                updateUserFromRequest(existingUser, updatedUserRequest);
                userRepository.save(existingUser);
                return mapToUserResponse(existingUser);
            });
    }

    private void updateUserFromRequest(User user, UserRequest userRequest) {
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());
        if (userRequest.getAddress() != null) {
            Address address = new Address();
            address.setCity(userRequest.getAddress()
                .getCity());
            address.setCountry(userRequest.getAddress()
                .getCountry());
            address.setStreet(userRequest.getAddress()
                .getStreet());
            address.setState(userRequest.getAddress()
                .getState());
            address.setZipcode(userRequest.getAddress()
                .getZipcode());
            user.setAddress(address);
        }
    }

    private UserResponse mapToUserResponse(User user) {
        UserResponse userResponse = new UserResponse();
        userResponse.setId(String.valueOf(user.getId()));
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setEmail(user.getEmail());
        userResponse.setPhone(user.getPhone());
        userResponse.setRole(user.getRole());
        if (user.getAddress() != null) {
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setCity(user.getAddress()
                .getCity());
            addressDTO.setCountry(user.getAddress()
                .getCountry());
            addressDTO.setStreet(user.getAddress()
                .getStreet());
            addressDTO.setState(user.getAddress()
                .getState());
            addressDTO.setZipcode(user.getAddress()
                .getZipcode());

            userResponse.setAddress(addressDTO);
        }
        return userResponse;
    }
}
