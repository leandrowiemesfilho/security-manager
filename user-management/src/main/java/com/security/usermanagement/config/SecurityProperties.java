package com.security.usermanagement.config;

import com.security.usermanagement.model.Jwt;
import com.security.usermanagement.model.Password;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app.security")
public class SecurityProperties {
    private Jwt jwt;
    private Password password;

    public Jwt getJwt() {
        return jwt;
    }

    public void setJwt(final Jwt jwt) {
        this.jwt = jwt;
    }

    public Password getPassword() {
        return password;
    }

    public void setPassword(final Password password) {
        this.password = password;
    }
}
