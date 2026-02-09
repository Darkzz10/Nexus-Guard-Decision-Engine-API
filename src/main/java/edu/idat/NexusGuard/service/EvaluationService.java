package edu.idat.NexusGuard.service;

import edu.idat.NexusGuard.dto.EvaluationRequest;
import edu.idat.NexusGuard.dto.EvaluationResponse;
import edu.idat.NexusGuard.model.Rule;
import edu.idat.NexusGuard.repository.RuleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EvaluationService {

    private final RuleRepository ruleRepository;

    public EvaluationService(RuleRepository ruleRepository) {
        this.ruleRepository = ruleRepository;
    }

    // CRUD de reglas

    public List<Rule> listarReglas() {
        return ruleRepository.findAll();
    }

    public Rule crearRegla(Rule rule) {
        return ruleRepository.save(rule);
    }

    public void eliminarRegla(Long id) {
        ruleRepository.deleteById(id);
    }

    public Optional<Rule> buscarPorId(Long id) {
        return ruleRepository.findById(id);
    }

    public Rule guardarRegla(Rule rule) {
        return ruleRepository.save(rule);
    }

    // --- evaluacion de datos

    public EvaluationResponse evaluate(EvaluationRequest request) {
        if (request == null || request.getFeatureKey() == null) {
            return new EvaluationResponse("ERROR", "DENEGADO", "Datos incompletos.");
        }

        Optional<Rule> ruleOptional = ruleRepository.findByFeatureKey(request.getFeatureKey());

        if (ruleOptional.isEmpty()) {
            return new EvaluationResponse(request.getFeatureKey(), "DENEGADO", "La regla no existe.");
        }

        Rule rule = ruleOptional.get();

        if (!rule.isActive()) {
            return new EvaluationResponse(rule.getFeatureKey(), "DENEGADO", "Regla desactivada.");
        }

        boolean mismoRol = rule.getRequiredRole().equalsIgnoreCase(request.getUserRole());
        boolean sueldoSuficiente = request.getMonthlyIncome() >= rule.getMinIncome();

        if (mismoRol && sueldoSuficiente) {
            return new EvaluationResponse(rule.getFeatureKey(), "APROBADO", "Cumple requisitos.");
        } else {
            return new EvaluationResponse(rule.getFeatureKey(), "DENEGADO", "No cumple rol o sueldo.");
        }
    }
}
