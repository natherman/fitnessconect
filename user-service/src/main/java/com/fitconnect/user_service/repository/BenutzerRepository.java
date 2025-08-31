package com.fitconnect.user_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fitconnect.user_service.model.Benutzer;

public interface BenutzerRepository extends JpaRepository<Benutzer, Long>{
	
}