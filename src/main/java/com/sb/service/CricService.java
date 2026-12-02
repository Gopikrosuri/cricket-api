package com.sb.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sb.model.Cricketers;
import com.sb.repository.CricRepository;

@Service
public class CricService {
	
	@Autowired
	CricRepository cricrepo;
	public Cricketers addCricketer(Cricketers cric) {
		return cricrepo.save(cric);
	}
	
	public List<Cricketers> getAllCricketers(){
		return cricrepo.findAll();
	}
}
