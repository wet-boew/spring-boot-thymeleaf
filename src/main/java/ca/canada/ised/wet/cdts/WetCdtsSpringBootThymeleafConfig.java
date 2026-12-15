/**
 *
 */
package ca.canada.ised.wet.cdts;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;

/**
 * WetCdtsSpringBootThymeleafConfig.
 *
 * Leave creation of LocalChangeInterceptor up to the apps. WETTemplateInterceptor will be component scanned
 * automatically, no need for bean creation here.
 *
 * Registered through META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports.
 *
 * @author Andrew Pitt
 * @since 1.0.0-SNAPSHOT
 */
@AutoConfiguration
@EnableConfigurationProperties
@ComponentScan(basePackages = "ca.canada.ised.wet.cdts.components")
public class WetCdtsSpringBootThymeleafConfig {

}
