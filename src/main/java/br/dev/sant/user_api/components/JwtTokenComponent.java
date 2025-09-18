package br.dev.sant.user_api.components;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtTokenComponent {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    // retorna data de expiração a partir de agora
    public Date getExpirationDate() {
        return new Date(System.currentTimeMillis() + expiration);
    }

    // gera um token JWT com subject = email e claim = role
    public String generateToken(String email, String role) {
        return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(getExpirationDate())
                .signWith(SignatureAlgorithm.HS256, secret)
                .compact();
    }

    // extrai todas as claims do token
    private Claims getClaims(String token) {
        return Jwts.parser()
                .setSigningKey(secret)
                .parseClaimsJws(token)
                .getBody();
    }

    // pega o email (subject) do token
    public String getUsernameFromToken(String token) {
        return getClaims(token).getSubject();
    }

    // pega a role salva no token
    public String getRoleFromToken(String token) {
        return getClaims(token).get("role", String.class);
    }

    // verifica se o token está válido (assinatura e expiração)
    public boolean validateToken(String token) {
        try {
            Claims claims = getClaims(token);
            Date expirationDate = claims.getExpiration();
            return expirationDate.after(new Date());
        } catch (Exception e) {
            return false;
        }
    }
}
