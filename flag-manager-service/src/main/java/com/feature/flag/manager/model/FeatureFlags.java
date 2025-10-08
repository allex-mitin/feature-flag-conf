package com.feature.flag.manager.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.Map;

@Data
@RequiredArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FeatureFlags {

    @NotNull
    private Map<String, Flag> flags;
    private Map<String, Object> metadata;


    @Data
    @RequiredArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static abstract class Flag<T> {
        @NotNull
        private State state;
        @NotNull
        private String defaultVariant;
        private Map<String, Object> metadata;
        private Map<String, T> variants;
        private Object targeting;
    }

    public static class BooleanFlag extends Flag<Boolean> {
    }

    public static class StringFlag extends Flag<String> {
    }

    public static class NumberFlag extends Flag<Integer> {
    }

    public static class ObjectFlag extends Flag<Object> {
    }

    public enum State {
        ENABLED, DISABLED
    }


}
