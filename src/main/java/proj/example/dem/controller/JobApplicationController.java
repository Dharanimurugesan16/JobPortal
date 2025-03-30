package proj.example.dem.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import proj.example.dem.model.JobApplication;
import proj.example.dem.service.JobApplicationService;

@RestController
@RequestMapping("/api/jobapp")
public class JobApplicationController {

    @Autowired
    private JobApplicationService jobappserv;

    @GetMapping("/get")
    public List<JobApplication> getAllJobApplications() {
        return jobappserv.getAllJobApplications();
    }
    @GetMapping("/status")
    public List<JobApplication> getJobByStatus(@RequestParam String status) {
        return jobappserv.getApplicationsByStatus(status);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getJobApplicationById(@PathVariable Long id) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("Invalid job application ID. It must be a positive number.");
        }
        JobApplication jobapp = jobappserv.getJobApplicationById(id);
        return jobapp != null ? ResponseEntity.ok(jobapp) : ResponseEntity.notFound().build();
    }
    @PostMapping("/post")
    public ResponseEntity<?> createJobApplication(@RequestBody JobApplication jbapp) {
        String validationError = validateJobApplication(jbapp);
        if (validationError != null) {
            return ResponseEntity.badRequest().body(validationError);
        }
    
    
        JobApplication savedJobApp = jobappserv.createJobApplication(jbapp);
        return ResponseEntity.ok("Job application added successfully: " + savedJobApp);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateJobApplication(@PathVariable Long id, @RequestBody JobApplication jbapp) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("Invalid job application ID. It must be a positive number.");
        }
        String validationError = validateJobApplication(jbapp);
        if (validationError != null) {
            return ResponseEntity.badRequest().body(validationError);
        }
        boolean exists = jobappserv.existsById(id);
        if (!exists) {
            return ResponseEntity.badRequest().body("Job application ID not found. Cannot update.");
        }

        jobappserv.updateJobApplication(id, jbapp);
        return ResponseEntity.ok("Job application updated successfully.");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteJobApplication(@PathVariable Long id) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("Invalid job application ID. It must be a positive number.");
        }
        boolean exists = jobappserv.existsById(id);
        if (!exists) {
            return ResponseEntity.badRequest().body("Job application ID not found. Cannot delete.");
        }

        jobappserv.deleteJobApplication(id);
        return ResponseEntity.ok("Job application deleted successfully.");
    }

    @GetMapping("/page")
    public Page<JobApplication> getPageApplications(@RequestParam int page, @RequestParam int size) {
        return jobappserv.getPageApplications(page, size);
    }

    @GetMapping("/sort")
    public List<JobApplication> sortByApplications() {
        return jobappserv.sortByApplications();
    }

    
    private String validateJobApplication(JobApplication jobapp) {
        if (jobapp.getId() <= 0) {
            return "Job application ID must be a positive number.";
        }
        
        if (jobapp.getCompany() == null || jobapp.getCompany().trim().isEmpty()) {
            return "Company name cannot be empty.";
        }
        if (jobapp.getCompany().length() < 3) {
            return "Company name must be at least 3 characters long.";
        }
        if (jobapp.getStatus() == null || jobapp.getStatus().trim().isEmpty()) {
            return "Application status cannot be empty.";
        }
        if (!jobapp.getStatus().matches("Pending|Accepted|Rejected|In Progress")) {
            return "Invalid application status. Must be 'Pending', 'Accepted', 'Rejected', or 'In Progress'.";
        }
        if (jobapp.getApplicationDate() == null || jobapp.getApplicationDate().isAfter(LocalDate.now())) {
            return "Application date cannot be in the future.";
        }
        if (jobapp.getResumeUrl() != null && !jobapp.getResumeUrl().matches("^(http|https)://.*$")) {
            return "Invalid Resume URL. It must be a valid URL.";
        }
       
        return null;
    }
}
