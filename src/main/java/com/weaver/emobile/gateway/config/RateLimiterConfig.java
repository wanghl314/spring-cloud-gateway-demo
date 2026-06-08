package com.weaver.emobile.gateway.config;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Configuration
public class RateLimiterConfig {

    @Bean
    public KeyResolver myKeyResolver() {
        return new MyKeyResolver();
    }

    private static class MyKeyResolver implements KeyResolver {

        @Override
        public Mono<String> resolve(ServerWebExchange exchange) {
            return Mono.justOrEmpty(exchange.getRequest().getURI().getPath());
        }

    }

}
