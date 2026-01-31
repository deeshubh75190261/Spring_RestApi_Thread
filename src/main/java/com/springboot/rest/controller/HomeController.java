package com.springboot.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.rest.service.ThreadService;

@RestController
public class HomeController {

	@Autowired
    private ThreadService threadService;
	
	@GetMapping("/home")
	public String homeController() {
		
		return "Home controller tash perform.";
	}

    @GetMapping("/startTask")
    public String triggerAsyncTask() {
    	
        for (int i = 1; i <= 5; i++) {
        	threadService.performAsyncTask(i);
        }
        return "Task generating.......";
    }
}
