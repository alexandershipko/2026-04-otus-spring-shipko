package ru.otus.hw.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "acl")
public record AclProperties(String classIdentityQuery, String sidIdentityQuery) {
}
