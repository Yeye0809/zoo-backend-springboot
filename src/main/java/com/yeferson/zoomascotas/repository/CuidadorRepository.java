package com.yeferson.zoomascotas.repository;

import com.yeferson.zoomascotas.entity.Cuidador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CuidadorRepository
            extends JpaRepository<Cuidador, Long> {
}
