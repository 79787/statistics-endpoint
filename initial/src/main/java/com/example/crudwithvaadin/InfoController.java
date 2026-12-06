package com.example.crudwithvaadin;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class InfoController {

	// GET /api/info
	@GetMapping("/api/info")
	public Map<String, String> info() {
		return Map.of(
				"studentId", "79792",
				"applicationName", "First Java CRUD REST",
				"version", "1.0.0");
	}
}
