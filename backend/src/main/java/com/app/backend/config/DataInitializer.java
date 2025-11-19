package com.app.backend.config;

import com.app.backend.model.User;
import com.app.backend.model.Category;
import com.app.backend.Repository.UserRepository;
import com.app.backend.Repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner{
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        try {
            System.out.println("🚀 Ejecutando DataInitializer...");

            // Eliminar y recrear usuarios para asegurar contraseñas correctas
            if(userRepository.existsByUsername("admin")){
                User existingAdmin = userRepository.findByUsername("admin").orElse(null);
                if (existingAdmin != null){
                    userRepository.delete(existingAdmin);
                    System.out.println("🗑️ Usuario ADMIN existente eliminado");
                }
            }

            if(userRepository.existsByUsername("coordinador")){
                User existingCoord = userRepository.findByUsername("coordinador").orElse(null);
                if (existingCoord != null){
                    userRepository.delete(existingCoord);
                    System.out.println("🗑️ Usuario COORDINADOR existente eliminado");
                }
            }

            // Crear usuario admin
            User admin = new User();
            admin.setUsername("admin");
            String adminPassword = "admin123";
            String encodedAdminPassword = passwordEncoder.encode(adminPassword);
            admin.setPassword(encodedAdminPassword);
            admin.setEmail("admin@app.com");
            admin.setRole(User.Role.ADMIN);
            admin.setActive(true);
            userRepository.save(admin);
            System.out.println("👤 Usuario ADMIN creado - username: admin, password: " + adminPassword);
            System.out.println("🔒 Password encoded: " + encodedAdminPassword.substring(0, 20) + "...");

            // Crear usuario coordinador
            User coordinador = new User();
            coordinador.setUsername("coordinador");
            String coordPassword = "coordinador123";
            String encodedCoordPassword = passwordEncoder.encode(coordPassword);
            coordinador.setPassword(encodedCoordPassword);
            coordinador.setEmail("coordinador@app.com");
            coordinador.setRole(User.Role.COORDINADOR);
            coordinador.setActive(true);
            userRepository.save(coordinador);
            System.out.println("👤 Usuario coordinador creado - username: coordinador, password: " + coordPassword);
            System.out.println("🔒 Password encoded: " + encodedCoordPassword.substring(0, 20) + "...");
            
            // Verificar que los usuarios se guardaron correctamente
            User verifyAdmin = userRepository.findByUsername("admin").orElse(null);
            User verifyCoord = userRepository.findByUsername("coordinador").orElse(null);
            
            if (verifyAdmin != null) {
                System.out.println("✅ Admin verificado: " + verifyAdmin.getUsername() + " - Activo: " + verifyAdmin.getActive() + " - Rol: " + verifyAdmin.getRole());
            } else {
                System.out.println("❌ Error: No se pudo verificar el usuario admin");
            }
            
            if (verifyCoord != null) {
                System.out.println("✅ Coordinador verificado: " + verifyCoord.getUsername() + " - Activo: " + verifyCoord.getActive() + " - Rol: " + verifyCoord.getRole());
            } else {
                System.out.println("❌ Error: No se pudo verificar el usuario coordinador");
            }

            System.out.println("🎉 DataInitializer completado exitosamente!");
            
        } catch (Exception e) {
            System.out.println("💥 ERROR en DataInitializer: " + e.getMessage());
            e.printStackTrace();
            // No lanzar la excepción para permitir que la aplicación continue
        }
    }
}