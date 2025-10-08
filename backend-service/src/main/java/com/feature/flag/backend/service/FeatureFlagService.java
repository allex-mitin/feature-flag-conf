package com.feature.flag.backend.service;

import dev.openfeature.sdk.OpenFeatureAPI;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class FeatureFlagService {

    private final OpenFeatureAPI openFeatureAPI;

    private static final String BOOLEAN_FEATURE_FLAG_NAME = "booleanFeatureFlag";
    private static final String NUMBER_FEATURE_FLAG_NAME = "numberFeatureFlag";

    public boolean getBooleanFlag() {
        log.debug("Get boolean feature flag");
        return openFeatureAPI.getClient().getBooleanValue(BOOLEAN_FEATURE_FLAG_NAME,false);
    }

    public int getNumberFeatureFlag() {
        log.debug("Get number feature flag");
        return openFeatureAPI.getClient().getIntegerValue(NUMBER_FEATURE_FLAG_NAME,-1);
    }

}
