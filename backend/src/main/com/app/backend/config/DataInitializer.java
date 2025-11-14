package com.app.backend.config;

import com.app.backend.model.User;
import com.app.backend.model.Category;
import com.app.backend.model.UserRepository;
import com.app.backend.model.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataIntializer implements CommandLineRunner{
@Autowired
private UserRepository userRepository;

@Autowired
private CategoryRepository categoryRepository;

@Autowired
private PasswordEncoder passwordEncoder;

@Override
public void run(String ... args) throws Exception {
    System.out.println("Ejecutando DataInitializer...*")

    //Eliminar y recrear usuarios para asegurar contraseñas correctas
    if(userRepository.existsByUsername("admin")){
        User existingAdmin = userRepository.findByUsername("admin").orElse(null);
    if (existingAdmin != null){
        userRepository.delete(existingAdmin);
        System.out.ptintln("Usuario ADMIN existente eliminado");
    }
}

 if(userRepository.existsByUsername("coordinador")){
        User existingCoord = userRepository.findByUsername("coordinador").orElse(null);
    if (existingCoord != null){
        userRepository.delete(existingCoord);
        System.out.ptintln("Usuario COORDINADOR existente eliminado");
    }
}

User admin =  new User();
admin.setUsername("admin");
admin.setPassword(passwordEncoder.encode("admin123"));
admin.setEmail("admin@app.com");
admin.setRole(user.Role.ADMIN);
admin.setActive(true);
userRepository.save(admin);
System.out.println("Usuario ADMIN creado - username: admin, password: admin123");

User cordinador =  new User();
cordinador.setUsername("cordinador");
cordinador.setPassword(passwordEncoder.encode("cordinador123"));
cordinador.setEmail("cordinador@app.com");
cordinador.setRole(user.Role.cordinador);
cordinador.setActive(true);
userRepository.save(cordinador);
System.out.println("Usuario cordinador creado - username: cordinador, password: cordinador123");

}