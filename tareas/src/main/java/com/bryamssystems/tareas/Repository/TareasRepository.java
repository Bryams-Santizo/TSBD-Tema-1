package com.bryamssystems.tareas.Repository;

import com.bryamssystems.tareas.Entity.TareasEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface TareasRepository extends JpaRepository<TareasEntity, Long> {
}
