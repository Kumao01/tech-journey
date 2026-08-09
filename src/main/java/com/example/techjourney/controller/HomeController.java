package com.example.techjourney.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.techjourney.service.StudyRecordService;

@Controller
public class HomeController {
    private final StudyRecordService studyRecordService;
    public HomeController(StudyRecordService studyRecordService) {
        this.studyRecordService = studyRecordService;
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }
}
