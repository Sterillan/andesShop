package co.com.sterillan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
    "co.com.sterillan",
    "co.com.sterillan.jpa.adapter",
    "co.com.sterillan.jpa.mapper"
})
@EntityScan(basePackages = "co.com.sterillan.jpa.entity")
@EnableJpaRepositories(basePackages = "co.com.sterillan.jpa.repository")
@ConfigurationPropertiesScan
public class MainApplication {
    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }
}
