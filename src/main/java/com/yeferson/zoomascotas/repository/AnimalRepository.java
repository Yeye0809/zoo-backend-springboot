package com.yeferson.zoomascotas.repository;

import com.yeferson.zoomascotas.entity.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnimalRepository  extends JpaRepository<Animal, Long>{
}
