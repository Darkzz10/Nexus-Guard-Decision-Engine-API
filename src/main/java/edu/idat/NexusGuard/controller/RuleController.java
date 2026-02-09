package edu.idat.NexusGuard.controller;

import edu.idat.NexusGuard.dto.EvaluationRequest;
import edu.idat.NexusGuard.dto.EvaluationResponse;
import edu.idat.NexusGuard.model.Rule;
import edu.idat.NexusGuard.service.EvaluationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/rules")
public class RuleController {

    private final EvaluationService service;

    public RuleController(EvaluationService service) {
        this.service = service;
    }


    @GetMapping
    public ResponseEntity<List<Rule>> listar() {
        List<Rule> lista = service.listarReglas();
        return ResponseEntity.ok(lista);
    }

    @PostMapping
    public ResponseEntity<Rule> crear(@RequestBody Rule rule) {
        Rule nuevaRegla = service.crearRegla(rule);
        return ResponseEntity.ok(nuevaRegla);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Rule> actualizar(@PathVariable Long id, @RequestBody Rule ruleDetails) {
        Optional<Rule> ruleOptional = service.buscarPorId(id);

        if (ruleOptional.isPresent()) {
            Rule rule = ruleOptional.get();
            rule.setFeatureKey(ruleDetails.getFeatureKey());
            rule.setMinIncome(ruleDetails.getMinIncome());
            rule.setRequiredRole(ruleDetails.getRequiredRole());
            rule.setActive(ruleDetails.isActive());

            return ResponseEntity.ok(service.guardarRegla(rule));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminarRegla(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/evaluate")
    public ResponseEntity<EvaluationResponse> evaluar(@RequestBody EvaluationRequest request) {
        EvaluationResponse response = service.evaluate(request);
        if (response.getStatus().equals("APROBADO")) {
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.status(403).body(response);
    }
}
