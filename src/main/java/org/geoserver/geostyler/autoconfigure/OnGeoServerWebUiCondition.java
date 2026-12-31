/* (c) 2026 Open Source Geospatial Foundation - all rights reserved
 * This code is licensed under the GPL 2.0 license, available at the root
 * application directory.
 */
package org.geoserver.geostyler.autoconfigure;

import java.util.stream.Stream;
import org.springframework.boot.autoconfigure.condition.ConditionOutcome;
import org.springframework.boot.autoconfigure.condition.SpringBootCondition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.env.Environment;
import org.springframework.core.type.AnnotatedTypeMetadata;

/** Matches in the webui service of GeoServer Cloud, the service with the style editor. */
class OnGeoServerWebUiCondition extends SpringBootCondition {

    private static final String SERVICE = "webui";

    @Override
    public ConditionOutcome getMatchOutcome(ConditionContext context, AnnotatedTypeMetadata metadata) {
        boolean enabled = isWebUiEnabled(context.getEnvironment());
        return new ConditionOutcome(enabled, "GeoServer webui service enabled: " + enabled);
    }

    private static boolean isWebUiEnabled(Environment env) {
        // GeoServer Cloud up to 3.0.2, and explicit override in later versions
        Boolean flag = env.getProperty("geoserver.service." + SERVICE + ".enabled", Boolean.class);
        if (flag != null) {
            return flag;
        }
        // GeoServer Cloud 3.0.3+
        String services = env.getProperty("geoserver.services", "");
        return Stream.of(services.split(","))
                .map(String::trim)
                .anyMatch(s -> s.equalsIgnoreCase(SERVICE) || s.equalsIgnoreCase("all"));
    }
}
