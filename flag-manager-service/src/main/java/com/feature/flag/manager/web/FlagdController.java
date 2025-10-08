package com.feature.flag.manager.web;

import com.feature.flag.manager.model.FeatureFlags;
import com.feature.flag.manager.storage.FeatureFlagsStorage;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class FlagdController {

    private final FeatureFlagsStorage featureFlagsStorage;

    @GetMapping("/flagd")
    public FeatureFlags flagd() {
        return featureFlagsStorage.getFeatureFlags();
    }

    @PatchMapping("/flagd")
    public FeatureFlags change(@RequestParam String flagName, @RequestBody String value) {
        return featureFlagsStorage.changeFlagValue(flagName, value);
    }

}
