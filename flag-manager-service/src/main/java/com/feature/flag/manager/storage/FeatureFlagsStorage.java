package com.feature.flag.manager.storage;

import com.feature.flag.manager.model.FeatureFlags;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class FeatureFlagsStorage {

    private final FeatureFlags featureFlags = new FeatureFlags();

    private static final String BOOLEAN_FEATURE_FLAG_NAME = "booleanFeatureFlag";
    private static final String NUMBER_FEATURE_FLAG_NAME = "numberFeatureFlag";


    @PostConstruct
    public void init(){
        featureFlags.setFlags(Map.of(
                BOOLEAN_FEATURE_FLAG_NAME, initBooleanFeatureFlag(),
                NUMBER_FEATURE_FLAG_NAME, initNumberFeatureFlag()
        ));
    }

    private FeatureFlags.Flag<Boolean> initBooleanFeatureFlag(){
        var booleanFlag = new FeatureFlags.BooleanFlag();
        booleanFlag.setState(FeatureFlags.State.ENABLED);
        booleanFlag.setVariants(Map.of("on", true, "off", false));
        booleanFlag.setDefaultVariant("on");
        booleanFlag.setMetadata(Map.of("version", "1.0.0"));
        return booleanFlag;
    }

    private FeatureFlags.Flag<Integer> initNumberFeatureFlag(){
        var numberFlag = new FeatureFlags.NumberFlag();
        numberFlag.setState(FeatureFlags.State.ENABLED);
        numberFlag.setVariants(Map.of(
                "zero", 0,
                "one", 1,
                "two", 2
        ));
        numberFlag.setDefaultVariant("one");
        return numberFlag;
    }


    public FeatureFlags getFeatureFlags(){
        return featureFlags;
    }

    public FeatureFlags changeFlagValue(String flagName, String value){
        var flag = featureFlags.getFlags().get(flagName);
        if(flag == null){
            throw new IllegalStateException("Feature flag not found: " + flagName);
        }
        flag.setDefaultVariant(value);
        return featureFlags;
    }







}
