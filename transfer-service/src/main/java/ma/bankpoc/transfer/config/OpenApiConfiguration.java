package ma.bankpoc.transfer.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {
    @Bean
    public OpenAPI transferOpenApi() {
        return new OpenAPI().info(new Info()
                .title("API des virements")
                .version("1.0.0")
                .description("API CQRS et Event Sourcing pour la gestion des virements."));
    }
}
