
package com.ciet.ciet_trophy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/registrations")
@CrossOrigin(origins = "*")
public class RegistrationController {

    @Autowired
    private RegistrationRepository repository;

    // Register a new team
    @PostMapping
    public ResponseEntity<Registration> registerTeam(
            @Valid @RequestBody Registration registration) {

        Registration saved = repository.save(registration);

        return ResponseEntity.ok(saved);
    }

    // View all registrations
    @GetMapping
    public List<Registration> getAllRegistrations() {
        return repository.findAll();
    }

    // View registration by ID
    @GetMapping("/{id}")
    public ResponseEntity<Registration> getRegistrationById(
            @PathVariable Long id) {

        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
