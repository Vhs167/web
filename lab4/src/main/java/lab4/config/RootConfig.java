package lab4.config;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan({"lab4.service", "lab4.storage"})
@PropertySource(value = "classpath:app.properties", encoding="UTF-8")
public class RootConfig {
}
