/* (c) 2026 Open Source Geospatial Foundation - all rights reserved
 * This code is licensed under the GPL 2.0 license, available at the root
 * application directory.
 */
package org.geoserver.geostyler.autoconfigure;

import static org.assertj.core.api.Assertions.assertThat;

import org.geoserver.wms.web.data.StyleComponentInfo;
import org.junit.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.support.GenericXmlApplicationContext;
import org.springframework.core.io.FileSystemResource;

public class GeoStylerAutoConfigurationTest {

    private final ApplicationContextRunner runner =
            new ApplicationContextRunner().withConfiguration(AutoConfigurations.of(GeoStylerAutoConfiguration.class));

    @Test
    public void enabledByWebUiServiceFlag() {
        runner.withPropertyValues("geoserver.service.webui.enabled=true")
                .run(context -> assertThat(context).hasSingleBean(StyleComponentInfo.class));
    }

    // GeoServer Cloud 3.0.3 sets geoserver.services and no service flag
    @Test
    public void enabledByServicesList() {
        runner.withPropertyValues("geoserver.services=webui")
                .run(context -> assertThat(context).hasSingleBean(StyleComponentInfo.class));
        runner.withPropertyValues("geoserver.services=wms, WebUI")
                .run(context -> assertThat(context).hasSingleBean(StyleComponentInfo.class));
    }

    @Test
    public void enabledForAllServices() {
        runner.withPropertyValues("geoserver.services=all")
                .run(context -> assertThat(context).hasSingleBean(StyleComponentInfo.class));
    }

    @Test
    public void serviceFlagWinsOverList() {
        runner.withPropertyValues("geoserver.service.webui.enabled=false", "geoserver.services=webui")
                .run(context -> assertThat(context).doesNotHaveBean(StyleComponentInfo.class));
    }

    @Test
    public void disabledInOtherServices() {
        runner.withPropertyValues("geoserver.service.wms.enabled=true")
                .run(context -> assertThat(context).doesNotHaveBean(StyleComponentInfo.class));
        runner.withPropertyValues("geoserver.services=wms,wps")
                .run(context -> assertThat(context).doesNotHaveBean(StyleComponentInfo.class));
    }

    @Test
    public void disabledWithoutServiceProperties() {
        runner.run(context -> assertThat(context).doesNotHaveBean(StyleComponentInfo.class));
    }

    // GeoServer reads the tab from applicationContext.xml: both must declare the same tab
    @Test
    public void sameTabAsXmlContext() {
        FileSystemResource xml = new FileSystemResource("src/main/resources/applicationContext.xml");
        try (GenericXmlApplicationContext geoServerContext = new GenericXmlApplicationContext(xml)) {
            StyleComponentInfo expected =
                    geoServerContext.getBean(GeoStylerAutoConfiguration.BEAN_NAME, StyleComponentInfo.class);

            runner.withPropertyValues("geoserver.services=webui").run(context -> {
                StyleComponentInfo actual =
                        context.getBean(GeoStylerAutoConfiguration.BEAN_NAME, StyleComponentInfo.class);
                assertThat(actual.getId()).isEqualTo(expected.getId());
                assertThat(actual.getTitleKey()).isEqualTo(expected.getTitleKey());
                assertThat(actual.getDescriptionKey()).isEqualTo(expected.getDescriptionKey());
                assertThat(actual.getComponentClass()).isEqualTo(expected.getComponentClass());
            });
        }
    }
}
