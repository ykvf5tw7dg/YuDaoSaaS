package org.springframework.boot.web.client;

import org.springframework.web.client.RestTemplate;

/**
 * Temporary Spring Boot 4 bridge for libraries compiled against the Boot 3 RestTemplateBuilder.
 * Kept for easy-trans, whose auto-configuration only calls {@link #build()}.
 */
public class RestTemplateBuilder {

    private final org.springframework.boot.restclient.RestTemplateBuilder delegate;

    public RestTemplateBuilder(org.springframework.boot.restclient.RestTemplateBuilder delegate) {
        this.delegate = delegate;
    }

    public RestTemplate build() {
        return delegate.build();
    }

}
