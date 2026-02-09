package edu.idat.NexusGuard.repository;

import edu.idat.NexusGuard.model.Rule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface RuleRepository extends JpaRepository<Rule, Long> {
    Optional<Rule> findByFeatureKey(String featureKey);
}
