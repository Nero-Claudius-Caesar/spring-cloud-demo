package cn.nero.filter;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.cloud.gateway.support.GatewayToStringStyler;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/11
 */
@Component
public class AddTraceRequestHeaderGatewayFilterFactory extends AbstractGatewayFilterFactory<AbstractGatewayFilterFactory.NameConfig> {

    private static final String TRACE_TEMPLATE = "trace-%d";

    public AddTraceRequestHeaderGatewayFilterFactory() {
        super(NameConfig.class);
    }

    @Override
    public List<String> shortcutFieldOrder() {
        return Collections.singletonList("name");
    }

    @Override
    public GatewayFilter apply(NameConfig config) {
        return new GatewayFilter() {
            @Override
            public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
                String name = (String) Objects.requireNonNull(config.getName(), "name must not be null");
                String trace = TRACE_TEMPLATE.formatted(System.currentTimeMillis());
                ServerHttpRequest request = exchange.getRequest()
                                                  .mutate()
                                                  .headers((httpHeaders -> httpHeaders.add(name, trace)))
                                                  .build();
                return chain.filter(exchange.mutate()
                                            .request(request)
                                            .build());
            }

            public String toString() {
                String name = config.getName();
                return GatewayToStringStyler.filterToStringCreator(AddTraceRequestHeaderGatewayFilterFactory.this).append("name", name != null ? name : "").toString();
            }
        };
    }
}
