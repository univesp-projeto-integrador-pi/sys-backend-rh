package br.com.system.rh.domain.service.impl;

import br.com.system.rh.application.exceptions.BusinessValidationException;
import br.com.system.rh.domain.model.UserEntity;
import br.com.system.rh.domain.model.request.UserRequest;
import br.com.system.rh.domain.model.response.StandardErrorResponse;
import br.com.system.rh.domain.model.response.UserResponse;
import br.com.system.rh.domain.repository.UserRepository;
import br.com.system.rh.domain.security.jwt.JwtTokenGenerator;
import br.com.system.rh.domain.service.UserAuthService;
import br.com.system.rh.domain.service.spring.UserDetailsImpl;
import br.com.system.rh.domain.utils.LocalDateTimeUtil;
import br.com.system.rh.domain.validation.ValidatorComponent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserAuthServiceImpl implements UserAuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ValidatorComponent userValidator;
    private final JwtTokenGenerator jwtTokenGenerator;
    private final AuthenticationManager authenticationManager;

    @Override
    public UserResponse register(UserRequest userRequest) throws BusinessValidationException {
        try {
            UserEntity userEntity = new UserEntity();
            userEntity.setUsername(userRequest.getUsername());
            userEntity.setUserEmail(userRequest.getUserEmail());
            userEntity.setHashPassword(passwordEncoder.encode(userRequest.getHashPassword()));
            userEntity.setCreatedAt(LocalDateTime.now());

            userRepository.saveAndFlush(userEntity);

            return UserResponse.builder()
                    .userId(userEntity.getUserId())
                    .username(userEntity.getUsername())
                    .userEmail(userEntity.getUserEmail())
                    .createdAt(LocalDateTimeUtil.format(userEntity.getCreatedAt()))
                    .messageDetail("Usuário criado, mas ainda sem roles de acesso, verifique com seu gestor de TI")
                    .build();

        } catch (Exception e) {
            log.error("Erro na requisição causado por {}", e.getMessage());
            throw new BusinessValidationException(StandardErrorResponse.builder()
                    .detail("Erro na requisição causado por " + e.getMessage())
                    .httpStatus(HttpStatus.BAD_REQUEST)
                    .build());
        }
    }

    @Override
    public UserResponse authenticate(UserRequest userRequest) throws BusinessValidationException {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            userRequest.getUserEmail(),
                            userRequest.getHashPassword()
                    )
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwtToken = jwtTokenGenerator.generateJwtToken(authentication);
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

            assert userDetails != null;
            return UserResponse.builder()
                    .userEmail(userDetails.getUserEmail())
                    .token(jwtToken)
                    .messageDetail("Autenticado com sucesso")
                    .build();

        } catch (Exception e) {
            log.error("Falha na autenticação: {}", e.getMessage());
            throw new BusinessValidationException(StandardErrorResponse.builder()
                    .detail("Credenciais inválidas")
                    .httpStatus(HttpStatus.UNAUTHORIZED)
                    .build());
        }
    }

}
