package com.sb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sb.model.Cricketers;
import com.sb.service.CricService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/cricket")
public class CricController {
	
	@Autowired
	CricService cricserv;
	@PostMapping("/add")
	public Cricketers addCricketer(@RequestBody Cricketers cric) {
		return cricserv.addCricketer(cric);
	}
	
	@GetMapping("/fetch")
	public List<Cricketers> getAllCricketers(){
		return cricserv.getAllCricketers();
	}
}
