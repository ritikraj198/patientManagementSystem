package com.pm.apigateway.filter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

//Why we are extending the AbstractGatewayFilter Factory bcz
//1. The abstract apply() method → you implement it with your JWT check.
//2. The auto-registration & naming → lets Spring Cloud Gateway know “this is a filter factory,”
// so you can use JwtValidation in YAML routes, by just the names
@Component
public class JwtValidationGatewayFilterFactory extends
        AbstractGatewayFilterFactory<Object> {

    //WebClient is capable of making the HTTP request
    private final WebClient webClient;

    public JwtValidationGatewayFilterFactory(WebClient.Builder webClientBuilder,
                                             @Value("${auth.service.url}") String authServiceUrl) {
        this.webClient = webClientBuilder.baseUrl(authServiceUrl).build();
    }

    @Override
    public GatewayFilter apply(Object config) {
        //exchange variable is the java object that represents the current request
        return (exchange, chain) -> {
            String token =
                    exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

            if(token == null || !token.startsWith("Bearer ")) {
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }

            return webClient.get()
                    .uri("/validate")// combines with the base URL
                    .header(HttpHeaders.AUTHORIZATION, token) //adds a token in the Header names Authorization
                    .retrieve() //executes the call, gets a response, it will receive a response, in our case the HTTP status code
                    .toBodilessEntity()//Converts the HTTP response into a Mono<ResponseEntity<Void>>
                    .then(chain.filter(exchange));//If the previous Mono completed successfully, continue with this other Mono
        };
    }
}