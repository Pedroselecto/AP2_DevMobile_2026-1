package com.ap2.gerenciadorSalas.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Aplica a regra para TODAS as rotas da sua API (ex: /aulas, /salas)
                .allowedOrigins("*") // Permite que o front-end de qualquer endereço se conecte
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Libera os métodos do nosso CRUD
                .allowedHeaders("*"); // Permite todos os cabeçalhos (essencial caso você adicione tokens de login no futuro)
    }
}