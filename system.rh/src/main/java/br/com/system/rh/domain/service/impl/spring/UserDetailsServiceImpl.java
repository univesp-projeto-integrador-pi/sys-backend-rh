package br.com.system.rh.domain.service.impl.spring;

import br.com.system.rh.domain.model.UserEntity;
import br.com.system.rh.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

  private final UserRepository userRepository;

  @Override
  @NullMarked
  public UserDetails loadUserByUsername(String userEmail) throws UsernameNotFoundException {
      UserEntity userEntity = userRepository.findByUserEmail(userEmail)
              .orElseThrow(() -> new RuntimeException("Perfil não encontrado: " + userEmail));

      log.info("Usuário encontrado: {}", userEntity.getUserEmail());
      return new UserDetailsImpl(userEntity);
  }

}