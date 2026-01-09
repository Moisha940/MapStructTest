package edu.sandbox;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class App {
    public static void main(String[] args) {
        ConfigurableApplicationContext configurableApplicationContext = SpringApplication.run(App.class, args);
        //Object o = configurableApplicationContext.getBean("simpleSourceDestinationMapperImpl");
        System.out.println("Hello World!");
    }
}

/*

Поскольку код для lombok и mapstruct генерируются во время компиляции, то надо их работу согласовать, добавив:
            <path>
              <groupId>org.projectlombok</groupId>
              <artifactId>-binding</artifactId>
              <version>0.2.0</version>
            </path>
- Сначала генерится lombok
- Затем генерится mapstruct

*/
