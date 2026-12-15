package org.example.projectm5.service;

import org.example.projectm5.exception.CustomEx.BadRequestEx;
import org.example.projectm5.exception.CustomEx.DuplicateResourceException;
import org.example.projectm5.exception.CustomEx.ResourceNotFoundException;
import org.example.projectm5.model.dto.request.AccountUpdateRequest;
import org.example.projectm5.model.dto.request.ChangePassRequest;
import org.example.projectm5.model.dto.response.AccountResponse;
import org.example.projectm5.model.entity.User;
import org.example.projectm5.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    //xem thong tin
    public AccountResponse getProfile(Long userId) {

        User user = userRepository.findById(userId).orElseThrow(() ->
                new ResourceNotFoundException("Người dùng không tồn tại"));

        return AccountResponse.builder()
                .id(userId)
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullname())
                .avatar(user.getAvatar())
                .address(user.getAddress())
                .phone(user.getPhone())
                .roles(user.getRoles()).build();

    }

    //cap nhat thong tin
    @Transactional
    public AccountResponse updateProfile(Long userId, AccountUpdateRequest request) {
        User user = userRepository.findById(userId).orElseThrow(() ->
                new ResourceNotFoundException("Người dùng không tồn tại"));

        //check username
        if (userRepository.existsByUsernameAndUserIdNot(request.getUsername(), userId)) {
            throw new DuplicateResourceException("Username da ton tai");
        }
        user.setUsername(request.getUsername());
        user.setAddress(request.getAddress());
        user.setAvatar(request.getAvatar());
        user.setFullname(request.getFullname());

        User updateUser = userRepository.save(user);

        return AccountResponse.builder()
                .id(userId)
                .username(updateUser.getUsername())
                .email(updateUser.getEmail())
                .fullName(updateUser.getFullname())
                .avatar(updateUser.getAvatar())
                .address(updateUser.getAddress())
                .phone(updateUser.getPhone())
                .roles(updateUser.getRoles())
                .build();

    }

    //thay doi mat khau
    @Transactional
    public void changePassword(Long userId, ChangePassRequest request) {

        User user = userRepository.findById(userId).orElseThrow(() ->
                new ResourceNotFoundException("Người dùng không tồn tại"));
//kiem tra mat khau
        if (!passwordEncoder.matches(
                request.getOldPassword(), user.getPassword())) {
            throw new BadRequestEx("Mật khẩu hiện tại không chính xác");
        }
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new BadRequestEx("Mat khẩu không khớp");
        }
//khong dung lai mk cu
        if (passwordEncoder.matches(
                request.getNewPassword(), user.getPassword())) {
            throw new BadRequestEx("Mật khẩu mới phải khác mật khẩu cũ");
        }
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
    }

}
