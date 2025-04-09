package com.inteli.web_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal para inicializar a aplicação Spring Boot.
 *
 * <p>
 * Esta classe utiliza a anotação {@code @SpringBootApplication} para ativar as configurações 
 * automáticas, o escaneamento de componentes e outras funcionalidades essenciais do Spring Boot.
 * </p>
 *
 * <p>
 * Ao executar o método {@code main}, a aplicação é iniciada por meio da classe 
 * {@code SpringApplication}.
 * </p>
 */
@SpringBootApplication
public class WebApiApplication {

    /**
     * Método principal da aplicação.
     *
     * <p>
     * Este método inicia a aplicação Spring Boot chamando {@code SpringApplication.run()} com a
     * classe {@code WebApiApplication} e os argumentos da linha de comando.
     * </p>
     *
     * @param args os argumentos da linha de comando
     */
    public static void main(String[] args) {
        SpringApplication.run(WebApiApplication.class, args);
    }

}
