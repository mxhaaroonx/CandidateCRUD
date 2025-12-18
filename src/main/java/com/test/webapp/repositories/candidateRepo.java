package com.test.webapp.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.webapp.model.Candidates;

public interface candidateRepo extends JpaRepository<Candidates, Integer>{
	
	public Candidates findByEmail(String email);
	
}
