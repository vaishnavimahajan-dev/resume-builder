package com.resume.builder.controller;

import com.resume.builder.entity.Resume;
import com.resume.builder.repository.ResumeRepository;
import com.resume.builder.service.ResumePdfService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ResumeController {

    private final ResumeRepository resumeRepository;
    private final ResumePdfService resumePdfService;

    public ResumeController(ResumeRepository resumeRepository,
                            ResumePdfService resumePdfService) {
        this.resumeRepository = resumeRepository;
        this.resumePdfService = resumePdfService;
    }

    // ---------------- FORM PAGE ----------------
    @GetMapping("/resume/form")
    public String showResumeForm(Model model) {
        model.addAttribute("resume", new Resume());
        return "resume-form";
    }

    // ---------------- SAVE RESUME ----------------
    @PostMapping("/resume/save")
    public String saveResume(@ModelAttribute Resume resume) {
        Resume saved = resumeRepository.save(resume);
        return "redirect:/resume/" + saved.getId();
    }

    // ---------------- VIEW RESUME ----------------
    @GetMapping("/resume/{id}")
    public String viewResume(@PathVariable Long id, Model model) {
        Resume resume = resumeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resume not found"));
        model.addAttribute("resume", resume);
        return "resume-view";
    }

    // ---------------- PDF DOWNLOAD ----------------
    @GetMapping("/resume/{id}/pdf")
    public ResponseEntity<byte[]> downloadPdf(@PathVariable Long id) {

        Resume resume = resumeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        byte[] pdf = resumePdfService.generatePdf(resume);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=resume.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    // ---------------- PDF DOWNLOAD (ALIAS) ----------------
    @GetMapping("/resume/download/{id}")
    public ResponseEntity<byte[]> downloadPdfAlias(@PathVariable Long id) {

        Resume resume = resumeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        byte[] pdf = resumePdfService.generatePdf(resume);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=resume.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
