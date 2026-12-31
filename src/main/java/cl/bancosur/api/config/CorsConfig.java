package cl.bancosur.api.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// Permite que el frontend (bancosur-web) llame a esta API desde el navegador.
// La web (puerto 4200) y la API (puerto 8081) son "orígenes" distintos, y el
// navegador bloquea esas llamadas salvo que la API diga que las acepta.
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    // Dirección del frontend; se define en application.properties
    @Value("${bancosur.web-url}")
    private String webUrl;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(webUrl)      // solo nuestra web, no cualquiera
                .allowedMethods("GET", "POST", "PUT", "DELETE");
    }
}
