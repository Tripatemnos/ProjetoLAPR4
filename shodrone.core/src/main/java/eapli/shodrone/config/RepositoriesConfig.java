package eapli.shodrone.config;

import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.infrastructure.persistence.RepositoryFactory;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@AllArgsConstructor
public class RepositoriesConfig {


    @Bean
    public RepositoryFactory repositoryFactory(){
        return PersistenceContext.repositories();
    }

}
