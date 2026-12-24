package com.bank.gateway.ratelimit;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class UserKeyResolver implements KeyResolver {

	@Override
	public Mono<String> resolve(ServerWebExchange exchange) {
		// TODO Auto-generated method stub
		return Mono.justOrEmpty( exchange.getRequest().getHeaders().getFirst("X-User-Id"))
				.switchIfEmpty(Mono.just(exchange.getRequest().getRemoteAddress().getAddress().getHostAddress()));
//	here mono.justOrEmpty() either returns a mono containing a single value or if the value is null it 
//		returns mono.empty()
//	switchIfEmpty()-> if mono.empty() is returned then it runs otherwise it won't run
		}

}
