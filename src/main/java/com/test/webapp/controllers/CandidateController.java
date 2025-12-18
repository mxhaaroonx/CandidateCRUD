package com.test.webapp.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.test.webapp.repositories.candidateRepo;

@Controller
@RequestMapping("/candidate")
public class CandidateController {
	
	@Autowired
	private candidateRepo canRepo;
	
	@GetMapping("/")
	public String getCandidates(Model model) {
		var candidates= canRepo.findAll(Sort.by(Sort.Direction.DESC,"id"));
		model.addAttribute("Candidates", candidates);
		return "candidates/index";
	}
	
	
	

}
