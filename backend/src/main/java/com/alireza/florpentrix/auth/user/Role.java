package com.alireza.florpentrix.auth.user;

import java.util.Set;
import static com.alireza.florpentrix.auth.user.Permission.*;

public enum Role {

    USER(Set.of(
            CONTENT_READ
    )),

    CONTENT_EDITOR(Set.of(
            CONTENT_READ,
            CONTENT_WRITE
    )),

    BILLING_ADMIN(Set.of(
            CONTENT_READ,
            BILLING_READ,
            BILLING_WRITE
    )),

    SUPER_ADMIN(Set.of(
            CONTENT_READ,
            CONTENT_WRITE,
            CONTENT_DELETE,
            BILLING_READ,
            BILLING_WRITE,
            USER_MANAGE,
            ADMIN_SYSTEM
    ));

    private final Set<Permission> permissions;

    Role(Set<Permission> permissions) {
        this.permissions = permissions;
    }

    public Set<Permission> getPermissions() {
        return permissions;
    }
}