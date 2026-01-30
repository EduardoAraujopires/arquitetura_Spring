package io.github.Curso_SpringBoot.arquiteturaspring;

import org.springframework.boot.Banner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;



@SpringBootApplication
@EnableConfigurationProperties
public class Application {

	public static void main(String[] args) {

		//SpringApplication.run(ArquiteturaspringApplication.class, args);

		SpringApplicationBuilder builder =  new SpringApplicationBuilder(Application.class);
		builder.bannerMode(Banner.Mode.OFF);
		builder.run(args);

		ConfigurableApplicationContext applicationContext = builder.context();
        //var produtoRepository = applicationContext.getBean("motor");
		ConfigurableEnvironment environment = applicationContext.getEnvironment();
		String AplicationName = environment.getProperty("spring.application.name");



	}

}
