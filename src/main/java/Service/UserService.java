package Service;

import Exception.CustomEx.DuplicateResourceException;
import Exception.CustomEx.ResourceNotFoundException;
import Model.Dto.Request.LoginRequest;
import Model.Dto.Request.RegisterRequest;
import Model.Dto.Resonse.LoginResponse;
import Model.Entity.Role;
import Model.Entity.RoleName;
import Model.Entity.User;
import Repository.RoleRepository;
import Repository.UserRepository;
import Security.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Set;

@Service
@RequiredArgsConstructor

public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final RoleRepository roleRepository;


    //register
    public User registerUser(RegisterRequest registerRequest){
        if (userRepository.existsByEmail(registerRequest.getEmail()) ){
            throw new DuplicateResourceException("Email da ton tai");
        }
        if (userRepository.existsByUsername(registerRequest.getUsername())){
            throw new DuplicateResourceException("Username da ton tai");
        }
        if(userRepository.existsByPhone(registerRequest.getPhone())){
            throw new DuplicateResourceException("Sdt da ton tai");
        }

        Role roleUser = roleRepository.findByRolename(RoleName.ROLE_USER).orElseThrow(()
        -> new ResourceNotFoundException("Khong tim thay Role"));

        User user = User.builder()
                .username(registerRequest.getUsername())
                .email(registerRequest.getEmail())
                .fullname(registerRequest.getFullname())
                .status(true)
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .avatar(registerRequest.getAvatar())
                .phone(registerRequest.getPhone())
                .address(registerRequest.getAddress())
                .isDeleted(true)
                .roles(Set.of(roleUser))
                .build();

        return userRepository.save(user);
    }

//login
public LoginResponse login(LoginRequest loginRequest){
    User user = userRepository.findByEmail(loginRequest.getEmail()).orElseThrow(()->
            new BadCredentialsException("Mat khau hoac email khong chinh xac"));
    if (!passwordEncoder.matches( loginRequest.getPassword(),user.getPassword())){
        throw new BadCredentialsException("Mat khau hoac email  khong chinh xac");
    }
    String accessToken = jwtProvider.generateAccessToken(user);
    return new LoginResponse(user.getUsername(),accessToken);

}
}
