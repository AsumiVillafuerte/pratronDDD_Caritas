package pe.edu.vallegrande.sigrc.specialties;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@EnableMongoAuditing // Fundamental para que createdAt y updatedAt funcionen
public class MsSpecialtiesApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsSpecialtiesApplication.class, args);
    }
}