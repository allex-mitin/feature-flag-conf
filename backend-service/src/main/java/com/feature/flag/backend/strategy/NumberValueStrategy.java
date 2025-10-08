package com.feature.flag.backend.strategy;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

public interface NumberValueStrategy {

    String process();


    @Slf4j
    @Component
    class ZeroValueStrategy implements NumberValueStrategy {
        @Override
        public String process() {
            return "Process 'zero' flag process";
        }
    }

    @Slf4j
    @Component
    class OneValueStrategy implements NumberValueStrategy {
        @Override
        public String process() {
            return "Process 'one' flag process";
        }
    }

    @Slf4j
    @Component
    class TwoValueStrategy implements NumberValueStrategy {
        @Override
        public String process() {
            return "Process 'two' flag process";
        }
    }

    @Slf4j
    @Component
    class DefaultValueStrategy implements NumberValueStrategy {
        @Override
        public String process() {
            return "Process default process";
        }
    }

}
