package com.resume.builder.controller;

import com.resume.builder.entity.Resume;
import com.resume.builder.service.ResumeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resume")
public class ResumeApiController {

    private final ResumeService resumeService;

    public ResumeApiController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PostMapping
    public Resume save(@RequestBody Resume resume) {
        return resumeService.saveResume(resume);   // ✅ FIXED
    }

    @GetMapping("/{id}")
    public Resume getById(@PathVariable Long id) {
        return resumeService.getResumeById(id);    // ✅ FIXED
    }
}
