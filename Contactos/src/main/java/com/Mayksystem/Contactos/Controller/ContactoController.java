package com.Mayksystem.Contactos.Controller;

import com.Mayksystem.Contactos.Entity.Contacto;
import com.Mayksystem.Contactos.Repository.ContactoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacto")
public class ContactoController {

    private final ContactoRepository contactoRepository;

    public ContactoController(ContactoRepository contactoRepository) {
        this.contactoRepository = contactoRepository;
    }

    // Obtener todos los contactos
    @GetMapping
    public List<Contacto> getAllContactos() {
        return contactoRepository.findAll();
    }

    // Crear un nuevo contacto
    @PostMapping
    public Contacto createContacto(@RequestBody Contacto contacto) {
        return contactoRepository.save(contacto);
    }

    // Buscar contacto por ID
    @GetMapping("/{id}")
    public Contacto getContactoById(@PathVariable String id) {
        return contactoRepository.findById(id).orElse(null);
    }

    // Eliminar contacto
    @DeleteMapping("/{id}")
    public void deleteContacto(@PathVariable String id) {
        contactoRepository.deleteById(id);
    }
}
