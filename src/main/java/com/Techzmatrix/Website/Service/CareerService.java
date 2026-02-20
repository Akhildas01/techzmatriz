package com.Techzmatrix.Website.Service;

import com.Techzmatrix.Website.entity.Career;
import com.Techzmatrix.Website.entity.CareerApplication;
import com.Techzmatrix.Website.Repository.CareerRepository;
import com.Techzmatrix.Website.Repository.CareerApplicationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CareerService {

    private final CareerRepository careerRepository;
    private final CareerApplicationRepository applicationRepository;

    // Constructor injection
    public CareerService(CareerRepository careerRepository,
                         CareerApplicationRepository applicationRepository) {
        this.careerRepository = careerRepository;
        this.applicationRepository = applicationRepository;
    }

    // Career CRUD
    public Career addCareer(Career career) {
        return careerRepository.save(career);
    }

    public List<Career> getAllCareers() {
        return careerRepository.findAll();
    }

    public Career getCareerById(Long id) {
        return careerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Career not found"));
    }

    public void deleteCareer(Long id) {
        careerRepository.deleteById(id);
    }

    // Career applications
    public CareerApplication applyToCareer(String name, String email, String phone, String message, Career career) {
        CareerApplication application = new CareerApplication(name, email, phone, message, career);
        return applicationRepository.save(application);
    }

    public List<CareerApplication> getApplicationsForCareer(Long careerId) {
        return applicationRepository.findByCareerId(careerId);
    }

    public CareerApplication markApplicationReplied(Long applicationId) {
        CareerApplication application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        application.setReplied(true); // ✅ works now
        return applicationRepository.save(application);
    }
}
