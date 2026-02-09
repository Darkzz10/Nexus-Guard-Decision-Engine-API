package edu.idat.NexusGuard.config;

import edu.idat.NexusGuard.model.Rule;
import edu.idat.NexusGuard.repository.RuleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RuleRepository repository;

    public DataInitializer(RuleRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        // regla para Tarjeta Gold
        Rule rule1 = new Rule();
        rule1.setFeatureKey("GOLD_CARD");
        rule1.setRequiredRole("VIP");
        rule1.setMinIncome(5000.0);
        rule1.setActive(true);
        repository.save(rule1);

        // regla para Préstamo Personal
        Rule rule2 = new Rule();
        rule2.setFeatureKey("LOAN_PREMIUM");
        rule2.setRequiredRole("CLIENTE");
        rule2.setMinIncome(2500.0);
        rule2.setActive(true);
        repository.save(rule2);

        System.out.println("Datos iniciales cargados en H2 correctamente."); //log de confirmacion
    }
}
