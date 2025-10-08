package com.feature.flag.backend.service;

import com.feature.flag.backend.strategy.NumberValueStrategy;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class HelloService {

    private final FeatureFlagService featureFlagService;

    private final NumberValueStrategy.ZeroValueStrategy zeroValueStrategy;
    private final NumberValueStrategy.OneValueStrategy oneValueStrategy;
    private final NumberValueStrategy.TwoValueStrategy twoValueStrategy;
    private final NumberValueStrategy.DefaultValueStrategy defaultValueStrategy;




    public String getMessage(){
        if(!featureFlagService.getBooleanFlag()){
            return "Message not available, because boolean flag disabled";
        }
        return switch (featureFlagService.getNumberFeatureFlag()){
            case 0 -> zeroValueStrategy.process();
            case 1 -> oneValueStrategy.process();
            case 2 -> twoValueStrategy.process();
            default -> defaultValueStrategy.process();
        };
    }

}
