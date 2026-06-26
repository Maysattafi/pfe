package com.pfe.backend.service;
import com.pfe.backend.model.Internship;
import com.pfe.backend.model.InternshipStatus;
import com.pfe.backend.repository.InternshipRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class InternshipService {
    private final InternshipRepository internshipRepository;

    public List<Internship> getAllInternships() {
        return internshipRepository.findAll();
    }

    public Optional<Internship> getInternshipById(String id) {
        return internshipRepository.findById(Integer.valueOf(id));
    }

    public List<Internship> getInternshipsByCompany(String companyId) {
        return internshipRepository.findByCompanyId(companyId);
    }

    public List<Internship> getOpenInternships() {
        return internshipRepository.findByStatus(InternshipStatus.OPEN);
    }

    public List<Internship> searchInternships(String keyword) {
        return internshipRepository.findByTitleContainingIgnoreCase(keyword);
    }

    public Internship saveInternship(Internship internship) {
        return internshipRepository.save(internship);
    }

    public void deleteInternship(String id) {
        internshipRepository.deleteById(Integer.valueOf(id));
    }
}
