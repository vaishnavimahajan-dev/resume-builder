package com.resume.builder.service;

import com.resume.builder.entity.Resume;

public interface ResumeService {

    Resume saveResume(Resume resume);

    Resume getResumeById(Long id);
}
