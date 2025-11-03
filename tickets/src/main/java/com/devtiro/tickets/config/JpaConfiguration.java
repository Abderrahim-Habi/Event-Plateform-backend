package com.devtiro.tickets.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing  // pour que @CreateDate and LastModifiedDate fonctionne
public class JpaConfiguration {
}
