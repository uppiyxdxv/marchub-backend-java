package com.marchub.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// ════════════════════════════════════════════════════════════
// CorsConfig — equivalent to:
//   app.use(cors({ origin: [...], methods: [...] }))
// in the Node.js version
// ════════════════════════════════════════════════════════════

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins(
                    "https://YOUR_GITHUB_USERNAME.github.io",   // 🔧 replace with your GitHub Pages URL
                    "http://localhost:5500",
                    "http://127.0.0.1:5500"
                )
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowedHeaders("*");
    }
}