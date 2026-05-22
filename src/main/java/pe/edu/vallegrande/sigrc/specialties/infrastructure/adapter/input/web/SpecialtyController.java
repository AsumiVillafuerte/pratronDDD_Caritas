package pe.edu.vallegrande.sigrc.specialties.infrastructure.adapter.input.web;

import java.math.BigDecimal;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import pe.edu.vallegrande.sigrc.specialties.domain.model.Specialty;
import pe.edu.vallegrande.sigrc.specialties.domain.model.SpecialtyStatus;
import pe.edu.vallegrande.sigrc.specialties.domain.port.input.SpecialtyService;
import pe.edu.vallegrande.sigrc.specialties.infrastructure.adapter.input.web.dto.request.SpecialtyRequest;
import pe.edu.vallegrande.sigrc.specialties.infrastructure.adapter.input.web.dto.request.SpecialtyUpdateRequest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/specialties")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:4200"}) // Especificar orígenes permitidos
public class SpecialtyController {

    private final SpecialtyService service;

    @GetMapping
    public Flux<Specialty> findAll() {
        return service.findAll();
    }

    @GetMapping("/active")
    public Flux<Specialty> findActive() {
        return service.findActive();
    }

    @GetMapping("/category/{category}")
    public Flux<Specialty> findByCategory(@PathVariable String category) {
        return service.findByCategory(category);
    }

    @GetMapping("/{id}")
    public Mono<Specialty> findById(@PathVariable String id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Specialty> create(@Valid @RequestBody SpecialtyRequest request) {
        Specialty domain = Specialty.builder()
                .code(request.getCode())
                .name(request.getName())
                .category(request.getCategory())
                .description(request.getDescription())
                .budget(request.getBudget())
                .spent(BigDecimal.ZERO)
                .color(request.getColor())
                .icon(request.getIcon())
                .status(SpecialtyStatus.ACTIVE)
                .build();
        return service.create(domain);
    }

    @PutMapping("/{id}")
    public Mono<Specialty> update(@PathVariable String id, @Valid @RequestBody SpecialtyUpdateRequest request) {
        Specialty domainUpdate = Specialty.builder()
                .name(request.getName())
                .category(request.getCategory())
                .description(request.getDescription())
                .build();
        return service.update(id, domainUpdate);
    }

    @PatchMapping("/{id}/disable")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> disable(@PathVariable String id) {
        return service.disable(id).then();
    }
}
