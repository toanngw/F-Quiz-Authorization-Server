package com.example.quiz_auth_server.config;


import com.example.quiz_auth_server.entity.Host;
import org.springframework.security.oauth2.server.authorization.OAuth2TokenType;
import org.springframework.security.oauth2.server.authorization.token.JwtEncodingContext;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenCustomizer;
import org.springframework.stereotype.Component;

@Component
public class OAuth2AccessTokenCustomizer implements OAuth2TokenCustomizer<JwtEncodingContext> {
    @Override
    public void customize(JwtEncodingContext context) {
        Object principleObj = context.getPrincipal().getPrincipal();

        if (principleObj instanceof Host host) {

            // Custom for both access_token and id_token
            context.getClaims().claim("status", host.getStatus());

            // Extra logic per token type
            if (OAuth2TokenType.ACCESS_TOKEN.equals(context.getTokenType())) {
                context.getClaims().claim("token_type", "access_token");
            } else if ("id_token".equals(context.getTokenType().getValue())) {
                context.getClaims().claim("token_type", "id_token");
                context.getClaims().claim("username", host.getUsername());
                context.getClaims().claim("email", host.getEmail());
            }

        }
    }
}
