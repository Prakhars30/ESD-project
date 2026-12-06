package com.academicerp.ta.controller;

import com.academicerp.ta.dto.MeDto;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MeController {

    /** React calls this first to learn who is logged in and with which role. */
    @GetMapping("/api/me")
    public MeDto me(@AuthenticationPrincipal OidcUser user) {
        String role = user.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(a -> a.startsWith("ROLE_"))
                .map(a -> a.substring("ROLE_".length()))
                .findFirst()
                .orElse("UNKNOWN");
        return new MeDto(user.getEmail(), user.getFullName(), role, user.getPicture());
    }
}
