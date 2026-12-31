/* (c) 2026 Open Source Geospatial Foundation - all rights reserved
 * This code is licensed under the GPL 2.0 license, available at the root
 * application directory.
 */
package org.geoserver.geostyler.autoconfigure;

import org.geoserver.wms.web.data.GeoStyler;
import org.geoserver.wms.web.data.StyleComponentInfo;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;

/**
 * Registers the GeoStyler tab of the style editor in GeoServer Cloud.
 *
 * <p>GeoServer finds the tab in the {@code applicationContext.xml} file of this jar. GeoServer Cloud does not read that
 * file from the jars added to its classpath, it loads their Spring Boot auto-configurations.
 */
@AutoConfiguration
@ConditionalOnClass(name = "org.geoserver.web.GeoServerApplication")
@Conditional(OnGeoServerWebUiCondition.class)
public class GeoStylerAutoConfiguration {

    static final String BEAN_NAME = "geostyler-preview";

    /** The same tab as the {@code geostyler-preview} bean of {@code applicationContext.xml}. */
    @Bean(name = BEAN_NAME)
    @ConditionalOnMissingBean(name = BEAN_NAME)
    // StyleComponentInfo extends the raw ComponentInfo type
    @SuppressWarnings("unchecked")
    public StyleComponentInfo geoStylerPreview() {
        StyleComponentInfo tab = new StyleComponentInfo();
        tab.setId("geoStyler");
        tab.setTitleKey("GeoStyler.page.title");
        tab.setDescriptionKey("GeoStyler.page.description");
        tab.setComponentClass(GeoStyler.class);
        return tab;
    }
}
