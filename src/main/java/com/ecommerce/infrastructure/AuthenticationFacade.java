package com.ecommerce.infrastructure;

import com.ecommerce.domain.model.User;
import org.springframework.security.core.Authentication;

public interface AuthenticationFacade {
    Authentication getAuthentication();
    User getCurrentUser();
}
