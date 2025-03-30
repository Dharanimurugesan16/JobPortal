package proj.example.dem.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import proj.example.dem.model.Job;
import proj.example.dem.service.JobService;
import org.springframework.data.domain.Page;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    @Autowired
    private JobService jobService;

    @GetMapping("/get")
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }
    @GetMapping("/{id}")
public ResponseEntity<?> getJobById(@PathVariable Long id) {
    if (id == null || id <= 0) {
        return ResponseEntity.badRequest().body("Invalid job ID. It must be a positive number.");
    }
    Job job = jobService.getJobById(id);
    return job != null ? ResponseEntity.ok(job) : ResponseEntity.notFound().build();
}
    @GetMapping("/location")
    public List<Job> getJobsByLocation(@RequestParam String location) {
        return jobService.getJobsByLocation(location);
    }
    @GetMapping("/title")
    public List<Job> getJobByTitle(@RequestParam String title) {
        return jobService.getJobByTitle(title);
    }
    @PostMapping("/post")
    public ResponseEntity<?> createJob(@RequestBody Job job) {
    
    
    String validationError = validateJob(job);
    if (validationError != null) {
        return ResponseEntity.badRequest().body(validationError);
    }

    
    if (job.getId() == null || job.getId() <= 0) {
        return ResponseEntity.badRequest().body("Job ID must be a positive number.");
    }

    
    boolean exists = jobService.existsByCompanyAndLocationAndTitle(job.getCompany(), job.getLocation(), job.getTitle());
    if (exists) {
        return ResponseEntity.badRequest().body("A job with the same company, location, and title already exists. Modify details.");
    }

    
    Job savedJob = jobService.createJob(job);
    return ResponseEntity.ok(savedJob);
}
    @PutMapping("/{id}")
public ResponseEntity<?> updateJob(@PathVariable Long id, @RequestBody Job jobDetails) {
    if (id == null || id <= 0) {
        return ResponseEntity.badRequest().body("Invalid job ID. It must be a positive number.");
    }

    
    boolean jobExists = jobService.existsById(id);
    if (!jobExists) {
        return ResponseEntity.badRequest().body("Job ID not found. Update failed.");
    }

    String validationError = validateJob(jobDetails);
    if (validationError != null) {
        return ResponseEntity.badRequest().body(validationError);
    }

    jobService.updateJob(id, jobDetails);
    return ResponseEntity.ok("Job updated successfully.");
}

@DeleteMapping("/{id}")
public ResponseEntity<?> deleteJob(@PathVariable Long id) {
    if (id == null || id <= 0) {
        return ResponseEntity.badRequest().body("Invalid job ID. It must be a positive number.");
    }

    boolean jobExists = jobService.existsById(id);
    if (!jobExists) {
        return ResponseEntity.badRequest().body("Job ID not found. Deletion failed.");
    }

    jobService.deleteJob(id);
    return ResponseEntity.ok("Job deleted successfully.");
}


    @GetMapping("/page")
    public Page<Job> getPageJob(@RequestParam int page, @RequestParam int size) {
        return jobService.getPageJob(page, size);
    }

    @GetMapping("/sort")
    public List<Job> sortByJob() {
        return jobService.sortByJob();
    }

    private String validateJob(Job job) {
        if (job.getLocation() == null || job.getLocation().trim().isEmpty()) {
            return "Location cannot be empty.";
        }
        if (job.getTitle() == null || job.getTitle().trim().isEmpty()) {
            return "Job title cannot be empty.";
        }
        return null;
    }
}
