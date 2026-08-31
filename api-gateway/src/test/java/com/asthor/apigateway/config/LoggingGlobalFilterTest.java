package com.asthor.apigateway.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.Ordered;
import org.springframework.mock.http.server.reactive.MockServerHttpRequest;
import org.springframework.mock.web.server.MockServerWebExchange;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class LoggingGlobalFilterTest {

    private LoggingGlobalFilter loggingGlobalFilter;
    private GatewayFilterChain chain;

    @BeforeEach
    void setUp() {
        loggingGlobalFilter = new LoggingGlobalFilter();
        chain = mock(GatewayFilterChain.class);
    }

    @Test
    void testFilterLogsAndChainsRequest() {
        MockServerHttpRequest request = MockServerHttpRequest
                .get("/api/v1/assets")
                .build();
        ServerWebExchange exchange = MockServerWebExchange.from(request);

        when(chain.filter(any(ServerWebExchange.class))).thenReturn(Mono.empty());

        Mono<Void> result = loggingGlobalFilter.filter(exchange, chain);

        StepVerifier.create(result)
                .verifyComplete();

        verify(chain).filter(exchange);
    }

    @Test
    void testGetOrder() {
        assertEquals(Ordered.LOWEST_PRECEDENCE, loggingGlobalFilter.getOrder());
    }
}
