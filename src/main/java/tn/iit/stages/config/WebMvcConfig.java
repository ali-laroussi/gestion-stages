package tn.iit.stages.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import tn.iit.stages.interceptor.AuthInterceptor;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    private final AuthInterceptor authInterceptor;

    public WebMvcConfig(AuthInterceptor authInterceptor) {
        this.authInterceptor = authInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/admin", "/admin/**", "/enseignant", "/enseignant/**",
                        "/etudiant", "/etudiant/**",
                        "/api/admin/**", "/api/enseignant/**", "/api/etudiant/**",
                        "/api/notifications/**", "/api/auth/me");
    }
}
