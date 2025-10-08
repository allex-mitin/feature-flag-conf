package com.feature.flag.backend.config;

import dev.openfeature.contrib.providers.flagd.Config;
import dev.openfeature.contrib.providers.flagd.FlagdOptions;
import dev.openfeature.contrib.providers.flagd.FlagdProvider;
import dev.openfeature.sdk.FeatureProvider;
import dev.openfeature.sdk.ImmutableContext;
import dev.openfeature.sdk.OpenFeatureAPI;
import dev.openfeature.sdk.Value;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import java.util.Arrays;
import java.util.Map;

@Configuration
@RequiredArgsConstructor
public class OpenFeatureConfig {

    private final Environment environment;

    @Bean
    public OpenFeatureAPI openFeatureAPI(FeatureProvider featureProvider) {
        var openFeatureAPI = OpenFeatureAPI.getInstance();
        openFeatureAPI.setProviderAndWait(featureProvider);
        openFeatureAPI.setEvaluationContext(new ImmutableContext(Map.of(
                "profile", new Value(Arrays.stream(environment.getActiveProfiles()).map(Value::new).toList())
        )));
        return openFeatureAPI;
    }

    @Bean
    public FeatureProvider featureProvider(
            @org.springframework.beans.factory.annotation.Value("${openfeature.flagd.host}") String host,
            @org.springframework.beans.factory.annotation.Value("${openfeature.flagd.port}") int port
    ) {
        return new FlagdProvider(
                FlagdOptions.builder()
                        .host(host)
                        .port(port)
                        .deadline(5000)
                        .resolverType(Config.Resolver.RPC)
                        .tls(false)
                        .build()
        );
    }


}
