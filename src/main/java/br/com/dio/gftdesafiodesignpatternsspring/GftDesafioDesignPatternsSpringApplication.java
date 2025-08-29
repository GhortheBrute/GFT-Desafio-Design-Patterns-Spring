package br.com.dio.gftdesafiodesignpatternsspring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Projeto Spring Boot gerado via IntelliJ.
 * Os seguintes módulos foram selecionados
 * - Spring Data JPA
 * - Spring Web
 * - H2 Database
 * - OpenFeign
 *
 * @author Ghor_the_Brute
 */

@EnableFeignClients
@SpringBootApplication
public class GftDesafioDesignPatternsSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(GftDesafioDesignPatternsSpringApplication.class, args);
    }

}
