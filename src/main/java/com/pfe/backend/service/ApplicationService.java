package com.pfe.backend.service;

import com.pfe.backend.model.Application;
import com.pfe.backend.model.ApplicationStatus;
import com.pfe.backend.repository.ApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class ApplicationService {
    private final ApplicationRepository applicationRepository;

    public List<Application> getApplicationsByCandidate(String candidateId) {
        return applicationRepository.findByCandidateId(candidateId);
    }

    public List<Application> getApplicationsByInternship(String internshipId) {
        return applicationRepository.findByInternshipId(internshipId);
    }

    public Optional<Application> getApplicationById(String id) {
        return applicationRepository.findById(id);
    }

    public Boolean hasAlreadyApplied(String candidateId, String internshipId) {
        return applicationRepository.existsByCandidateIdAndInternshipId(candidateId, internshipId);
    }

    public Application saveApplication(Application application) {
        return applicationRepository.save(application);
    }

    public Application updateStatus(String id, ApplicationStatus status) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        application.setStatus(status);
        return applicationRepository.save(application);
    }

    public void deleteApplication(String id) {
        applicationRepository.deleteById(id);
    }

}
