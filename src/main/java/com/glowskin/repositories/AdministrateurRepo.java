package com.glowskin.repositories;

import com.glowskin.entities.Administrateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdministrateurRepo extends JpaRepository<Administrateur,Integer> {
}
