package com.bank.gateway.filter;

import java.util.UUID;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class CorrelationIdFilter implements GlobalFilter,Ordered {
	private static final String CorrelationId = "X-Correlation-Id";
	@Override
	public int getOrder() {
		// TODO Auto-generated method stub
		return -2;
	}

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
	    String currentCorrelationId = exchange.getRequest().getHeaders().getFirst(CorrelationId);
	    if(currentCorrelationId == null ) {
	    	currentCorrelationId =UUID.randomUUID().toString();
	    	exchange.getResponse().getHeaders().add(CorrelationId, currentCorrelationId);
	    }
		// TODO Auto-generated method stub
		return chain.filter(exchange);
	}

}
