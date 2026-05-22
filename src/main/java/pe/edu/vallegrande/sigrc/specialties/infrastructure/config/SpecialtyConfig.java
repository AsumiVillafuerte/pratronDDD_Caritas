package pe.edu.vallegrande.sigrc.specialties.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import pe.edu.vallegrande.sigrc.specialties.application.service.SpecialtyServiceImpl;
import pe.edu.vallegrande.sigrc.specialties.domain.port.input.SpecialtyService;
import pe.edu.vallegrande.sigrc.specialties.domain.port.output.SpecialtyRepository;

@Configuration
public class SpecialtyConfig {

    /**
     * Crea el servicio de especialidades usando el puerto de salida disponible.
     *
     * La inyección manual permite mantener la capa de aplicación independiente de la
     * implementación concreta del repositorio.
     */
    @Bean
    public SpecialtyService specialtyService(SpecialtyRepository repository) {
        // Inyección de dependencias manual para mantener pura la capa de aplicación
        return new SpecialtyServiceImpl(repository);
    }
}
