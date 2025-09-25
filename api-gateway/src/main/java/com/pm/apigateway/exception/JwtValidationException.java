package com.pm.apigateway.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

//It tells Spring: “Whenever an exception happens anywhere,
// check this class to see if we know how to handle it.
@RestControllerAdvice
public class JwtValidationException {
    //If a WebClientResponseException.Unauthorized is thrown, handle it here.
    @ExceptionHandler(WebClientResponseException.Unauthorized.class)
    public Mono<Void> handleUnauthorizedException(ServerWebExchange exchange){
        //Sets the outgoing response status to 401 Unauthorized.
        //Completes the response without a body.
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        return exchange.getResponse().setComplete();
    }
}