package com.Techzmatrix.Website.controller;

import com.Techzmatrix.Website.Service.CareerService;
import com.Techzmatrix.Website.entity.Career;
import com.Techzmatrix.Website.entity.CareerApplication;
import com.Techzmatrix.Website.dto.CareerDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/careers")
public class CareerController {

    private final CareerService careerService;

    public CareerController(CareerService careerService) {
        this.careerService = careerService;
    }

    // 1️⃣ Add new career (fixed path first)
    @PostMapping("/add")
    public Career addCareer(@RequestBody CareerDto dto) {
        Career career = new Career();
        career.setTitle(dto.getTitle());
        career.setDescription(dto.getDescription());
        career.setLocation(dto.getLocation());
        career.setType(dto.getType());
        return careerService.addCareer(career);
    }

    // 2️⃣ Get all careers
    @GetMapping("/all")
    public List<Career> getAllCareers() {
        return careerService.getAllCareers();
    }

    // 3️⃣ Apply to career (fixed path)
    @PostMapping("/{id}/apply")
    public CareerApplication applyToCareer(
            @PathVariable Long id,
            @RequestBody Map<String, String> payload) {

        Career career = careerService.getCareerById(id);
        String name = payload.get("name");
        String email = payload.get("email");
        String phone = payload.get("phone");
        String message = payload.get("message");

        return careerService.applyToCareer(name, email, phone, message, career);
    }

    // 4️⃣ Get all applications for career
    @GetMapping("/{id}/applications")
    public List<CareerApplication> getApplications(@PathVariable Long id) {
        return careerService.getApplicationsForCareer(id);
    }

    // 5️⃣ Get career by id (variable path, put after fixed paths)
    @GetMapping("/{id}")
    public Career getCareer(@PathVariable Long id) {
        return careerService.getCareerById(id);
    }

    // 6️⃣ Delete career
    @DeleteMapping("/{id}")
    public String deleteCareer(@PathVariable Long id) {
        careerService.deleteCareer(id);
        return "Career deleted successfully";
    }

    // 7️⃣ Mark application as replied
    @PutMapping("/applications/{applicationId}/replied")
    public CareerApplication markReplied(@PathVariable Long applicationId) {
        return careerService.markApplicationReplied(applicationId);
    }
}
