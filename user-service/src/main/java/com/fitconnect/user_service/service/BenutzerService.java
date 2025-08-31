package com.fitconnect.user_service.service;
import org.springframework.stereotype.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import com.fitconnect.user_service.model.Benutzer;
import com.fitconnect.user_service.repository.BenutzerRepository;

@Service

public class BenutzerService {
	@Autowired
	private BenutzerRepository repository;
	public Benutzer speichern(Benutzer benutzer) {
		return repository.save(benutzer);
	}
		public List<Benutzer> alleBenutzer(){
			return repository.findAll();
		}
}