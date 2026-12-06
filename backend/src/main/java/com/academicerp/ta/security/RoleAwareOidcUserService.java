package com.academicerp.ta.security;

import com.academicerp.ta.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class RoleAwareOidcUserService implements OAuth2UserService<OidcUserRequest, OidcUser> {

    public static final String FACULTY_DEPARTMENT = "Faculty";

    private final OidcUserService googleUserService = new OidcUserService();
    private final EmployeeRepository employeeRepository;
    private final Set<String> adminEmails;

    public RoleAwareOidcUserService(EmployeeRepository employeeRepository,
                                    @Value("${app.admin-emails}") String adminEmails) {
        this.employeeRepository = employeeRepository;
        this.adminEmails = Arrays.stream(adminEmails.split(","))
                .map(String::trim)
                .map(String::toLowerCase)
                .filter(e -> !e.isEmpty())
                .collect(Collectors.toSet());
    }

    @Override
    public OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {
        // 1. Let Spring fetch the user's details from Google
        OidcUser googleUser = googleUserService.loadUser(userRequest);
        String email = googleUser.getEmail() == null ? "" : googleUser.getEmail().toLowerCase();

        // 2. Decide the role from the email
        String role;
        if (adminEmails.contains(email)) {
            role = "ROLE_ADMIN";
        } else if (employeeRepository.existsByEmailIgnoreCaseAndDepartment_Name(email, FACULTY_DEPARTMENT)) {
            role = "ROLE_USER";   // Normal User = faculty
        } else {
            throw new OAuth2AuthenticationException(
                    new OAuth2Error("access_denied"), "Email " + email + " is not registered");
        }

        // 3. Return the same Google user, but carrying our role
        return new DefaultOidcUser(
                List.of(new SimpleGrantedAuthority(role)),
                googleUser.getIdToken(),
                googleUser.getUserInfo(),
                "email");
    }
}
