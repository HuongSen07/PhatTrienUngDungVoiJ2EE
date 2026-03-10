package com.example.BT05_2280602731_NguyenThiHuongSen.config;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Account;
import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Role;
import com.example.BT05_2280602731_NguyenThiHuongSen.repository.AccountRepository;
import com.example.BT05_2280602731_NguyenThiHuongSen.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(RoleRepository roleRepository,
                      AccountRepository accountRepository,
                      PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_ADMIN")));

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_USER")));

        if (accountRepository.findByUsername("admin").isEmpty()) {
            Account admin = new Account();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEnabled(true);
            admin.setRoles(Set.of(adminRole, userRole));
            accountRepository.save(admin);
        }

        if (accountRepository.findByUsername("user1").isEmpty()) {
            Account user = new Account();
            user.setUsername("user1");
            user.setPassword(passwordEncoder.encode("123456"));
            user.setEnabled(true);
            user.setRoles(Set.of(userRole));
            accountRepository.save(user);
        }
    }
}