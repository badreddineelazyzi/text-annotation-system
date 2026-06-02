package com.nlp.annotation.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Collection;

/**
 * Redirects the user to a role-specific landing page after successful authentication.
 * <ul>
 *   <li><b>ADMIN</b>  → {@code /admin/datasets}</li>
 *   <li><b>ANNOTATOR</b> → {@code /annotator/tasks}</li>
 * </ul>
 */
@Slf4j
@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private static final String ADMIN_TARGET     = "/admin/datasets";
    private static final String ANNOTATOR_TARGET  = "/annotator/tasks";
    private static final String FALLBACK_TARGET   = "/";

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        String redirectUrl = FALLBACK_TARGET;

        for (GrantedAuthority authority : authorities) {
            String role = authority.getAuthority();
            if ("ROLE_ADMIN".equals(role)) {
                redirectUrl = ADMIN_TARGET;
                break;
            } else if ("ROLE_ANNOTATOR".equals(role)) {
                redirectUrl = ANNOTATOR_TARGET;
                break;
            }
        }

        log.info("User '{}' authenticated with role [{}] → redirecting to {}",
                authentication.getName(),
                authorities.stream().map(GrantedAuthority::getAuthority).reduce((a, b) -> a + ", " + b).orElse("NONE"),
                redirectUrl);

        response.sendRedirect(redirectUrl);
    }
}
