package com.inteli.web_api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Classe de testes para a aplicação WebApi.
 * 
 * <p>
 * Esta classe realiza um teste de integração para verificar se o contexto do Spring Boot
 * é carregado corretamente. A anotação {@code @SpringBootTest} garante que todo o contexto 
 * da aplicação seja iniciado para possibilitar os testes de integração.
 * </p>
 */
@SpringBootTest
class WebApiApplicationTests {

    /**
     * Testa se o contexto da aplicação é carregado corretamente.
     * 
     * <p>
     * Este método é executado para confirmar que o contexto do Spring Boot é instanciado
     * sem erros, evidenciando que a configuração básica da aplicação está correta.
     * </p>
     */
    @Test
    void contextLoads() {
    }
}
