package com.marchub.backend;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// ════════════════════════════════════════════════════════════
// BackendApplication.java — equivalent to:
//   app.listen(PORT, () => console.log('Server running'))
// Spring Boot starts an embedded web server (Tomcat) automatically
// ════════════════════════════════════════════════════════════

@SpringBootApplication
@RestController
public class BackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
        System.out.println("🚀 MarcHub Java backend running");
    }

    // Health check — same purpose as app.get('/') in Node version,
    // Render pings this URL to keep the free-tier server awake
    @GetMapping("/")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "MarcHub Java backend is running ✅");
        return response;
    }
}
