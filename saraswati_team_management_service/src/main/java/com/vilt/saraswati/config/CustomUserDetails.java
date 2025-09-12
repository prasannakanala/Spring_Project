//package com.vilt.saraswati.config;
//
//import java.util.Collection;
//
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.userdetails.User;
//
//import java.util.Collection;
//
//public class CustomUserDetails extends User {
//    private final Long organizerId;
//
//    public CustomUserDetails(String username, Collection<? extends GrantedAuthority> authorities, Long organizerId) {
//        super(username, "", authorities);
//        this.organizerId = organizerId;
//    }
//
//    public Long getOrganizerId() {
//        return organizerId;
//    }
//}
//
//
