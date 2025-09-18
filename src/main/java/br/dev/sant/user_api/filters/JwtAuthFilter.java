package br.dev.sant.user_api.filters;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import br.dev.sant.user_api.components.JwtTokenComponent;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtTokenComponent jwtTokenComponent;

    public JwtAuthFilter(JwtTokenComponent jwtTokenComponent) {
        this.jwtTokenComponent = jwtTokenComponent;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);

            if (jwtTokenComponent.validateToken(token)) {
                String username = jwtTokenComponent.getUsernameFromToken(token);
                String role = jwtTokenComponent.getRoleFromToken(token);

                // cria Authentication com a role do token
                var auth = new UsernamePasswordAuthenticationToken(
                        username,
                        null,
                        List.of(() -> "ROLE_" + role) // Spring exige prefixo ROLE_
                );

                auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // popula o SecurityContext
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        // segue o fluxo normal
        filterChain.doFilter(request, response);
    }
}