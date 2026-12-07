package com.koda.tiket.config;

import org.slf4j.Logger;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration(proxyBeanMethods = false)
@Profile("dev")
public class DevelopmentConfiguration {
  private static final Logger log = org.slf4j.LoggerFactory.getLogger(DevelopmentConfiguration.class);

  @Bean
  public ApplicationRunner developmentStartupLogger(TicketProperties properties) {
    return args -> {
      log.info("Development environment is active");
      log.info("Ticket configuration: minPrice={}, maxPageSize={}", properties.minPrice(), properties.maxPageSize());
    };
  }
}
