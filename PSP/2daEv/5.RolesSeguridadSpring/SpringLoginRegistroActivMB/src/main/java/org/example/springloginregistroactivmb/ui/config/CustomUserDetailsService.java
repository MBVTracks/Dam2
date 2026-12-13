package org.example.springloginregistroactivmb.ui.config;

import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.dao.repositories.imp.UserRepository;
import org.example.springloginregistroactivmb.domain.model.Role;
import org.example.springloginregistroactivmb.domain.model.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepository.getUserByName(username);

        if (user == null)
            throw new UsernameNotFoundException(Constants.USER_NOT_FOUND);

        UserDetails u =  org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .authorities(
                        user.getRoles().stream()
                        .map(Role::getName)
                        .toArray(String[]::new))
                .build();

        return u;
    }
}
