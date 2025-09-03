package com.abc.mm.service;
import com.abc.mm.entity.Account;
import com.abc.mm.exception.ResourceAlreadyExistException;
import com.abc.mm.payload.AuthResponse;
import com.abc.mm.payload.LoginRequest;
import com.abc.mm.payload.RegisterRequest;
import com.abc.mm.repository.AccountRepository;
import com.abc.mm.security.JwtTokenProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AppAuthenticationServiceImpl implements AppAuthenticationService {
    private final AccountRepository accountRepository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AppAuthenticationServiceImpl(AccountRepository accountRepository, AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder, JwtTokenProvider jwtTokenProvider) {
        this.accountRepository = accountRepository;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Override
    public AuthResponse login(LoginRequest dto) {
        var authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.email(), dto.password()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        var token =jwtTokenProvider.generateToken(authentication);
        return new AuthResponse("success",token);
    }

    @Override
    public AuthResponse register(RegisterRequest dto) {
        if(accountRepository.existsAccountByEmail(dto.email())){
            throw new ResourceAlreadyExistException("Account with provided email  already exists");
        }
        var user = Account.builder()
                .username(dto.username())
                .email(dto.email())
                .password(passwordEncoder.encode(dto.password()))
                .build();
        var savedUser =accountRepository.save(user);
        return new AuthResponse("success","User Register successful");
    }
}
