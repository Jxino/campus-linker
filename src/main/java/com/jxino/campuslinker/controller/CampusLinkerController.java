package com.jxino.campuslinker.controller;

import com.jxino.campuslinker.domain.ProjectSummary;
import com.jxino.campuslinker.service.CampusLinkerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/campus-linker")
public class CampusLinkerController {
    private final CampusLinkerService service;

    public CampusLinkerController(CampusLinkerService service) {
        this.service = service;
    }

    @GetMapping
    public ProjectSummary summary() {
        return service.getSummary();
    }
}
