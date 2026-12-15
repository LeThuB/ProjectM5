package org.example.projectm5.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.example.projectm5.model.entity.Address;
import org.example.projectm5.model.entity.User;
import org.example.projectm5.repository.AddressRepository;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;

    public void saveAddressIfNotExists(
            User user,
            String fullAddress,
            String phone,
            String receiveName) {

        String address = fullAddress.trim();

        if (!addressRepository.existsByUserUserIdAndFullAddressIgnoreCase(user.getUserId(), address)) {
            Address newAddress = Address.builder()
                    .user(user)
                    .fullAddress(address)
                    .phone(phone)
                    .receiveName(receiveName)
                    .build();

            addressRepository.save(newAddress);
        }
    }
}
