package projectM5.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import projectM5.model.entity.Address;
import projectM5.model.entity.User;
import projectM5.repository.AddressRepository;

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
