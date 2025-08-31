package com.fitconnect.user_service.controller;
import com.fitconnect.user_service.model.Benutzer;
import com.fitconnect.user_service.service.BenutzerService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
@RestController
@RequestMapping("/api/benutzer")


public class BenutzerController {
@Autowired
private BenutzerService service;
@PostMapping
public Benutzer speichern (@RequestBody Benutzer benutzer) {
	return service.speichern(benutzer);
}
@GetMapping
public List <Benutzer> alle() {
	return service.alleBenutzer();
}
}
