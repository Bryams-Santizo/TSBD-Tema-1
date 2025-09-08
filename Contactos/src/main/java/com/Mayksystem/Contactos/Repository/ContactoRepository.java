package com.Mayksystem.Contactos.Repository;


import com.Mayksystem.Contactos.Entity.Contacto;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactoRepository extends MongoRepository<Contacto, String> {
}
