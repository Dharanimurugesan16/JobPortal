package proj.example.dem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import proj.example.dem.model.JobSeeker;
import proj.example.dem.service.JobSeekerService;
import java.util.List;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/api/jobseekers")
public class JobSeekerController {

    @Autowired
    private JobSeekerService jobseekserv;

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.com$";

    private static final String PHONE_REGEX = "^[6-9]\\d{9}$";

    private static final String URL_REGEX = "^(http|https)://.*$";

    @GetMapping("/get")
    public List<JobSeeker> getAllJobSeekers() {
        return jobseekserv.getAllJobSeekers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobSeeker> getJobSeekerById(@PathVariable Long id) {
        JobSeeker jbseek = jobseekserv.getJobSeekerById(id);
        return jbseek != null ? ResponseEntity.ok(jbseek) : ResponseEntity.notFound().build();
    }
    @GetMapping
    public List<JobSeeker> getJobSeekersBySkills(@RequestParam List<String> skills) {
        return jobseekserv.getJobSeekersBySkills(skills);
    }
    @PostMapping("/post")
    public ResponseEntity<?> createJobSeeker(@RequestBody JobSeeker jbseek) {
        
        if (jbseek.getId() == null || jbseek.getId() <= 0) {
            return ResponseEntity.badRequest().body("ID must be a positive number.");
        }

        if (jbseek.getName() == null || jbseek.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Name cannot be empty.");
        }

        if (jbseek.getEmail() == null || jbseek.getEmail().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Email cannot be empty.");
        }
        if (!Pattern.matches(EMAIL_REGEX, jbseek.getEmail())) {
            return ResponseEntity.badRequest().body("Invalid email format.");
        }

        if (jbseek.getPhoneNumber() == null || !Pattern.matches(PHONE_REGEX, jbseek.getPhoneNumber())) {
            return ResponseEntity.badRequest().body("Invalid phone number. Must be a 10-digit Indian number starting with 6-9.");
        }

        if (jbseek.getResumeUrl() == null || !Pattern.matches(URL_REGEX, jbseek.getResumeUrl())) {
            return ResponseEntity.badRequest().body("Invalid resume URL. Must start with 'http://' or 'https://'.");
        }
       
        JobSeeker savedJobSeeker = jobseekserv.createJobSeeker(jbseek);
        return ResponseEntity.ok(savedJobSeeker);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateJobSeeker(@PathVariable Long id, @RequestBody JobSeeker jbseek) {
        if (jbseek.getId() == null || jbseek.getId() <= 0) {
            return ResponseEntity.badRequest().body("ID must be a positive number.");
        }

        if (jbseek.getName() == null || jbseek.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Name cannot be empty.");
        }

        if (jbseek.getEmail() == null || jbseek.getEmail().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Email cannot be empty.");
        }
        if (!Pattern.matches(EMAIL_REGEX, jbseek.getEmail())) {
            return ResponseEntity.badRequest().body("Invalid email format.");
        }

        if (jbseek.getPhoneNumber() == null || !Pattern.matches(PHONE_REGEX, jbseek.getPhoneNumber())) {
            return ResponseEntity.badRequest().body("Invalid phone number. Must be a 10-digit Indian number starting with 6-9.");
        }

        if (jbseek.getResumeUrl() == null || !Pattern.matches(URL_REGEX, jbseek.getResumeUrl())) {
            return ResponseEntity.badRequest().body("Invalid resume URL. Must start with 'http://' or 'https://'.");
        }

        jobseekserv.updateJobSeeker(id, jbseek);
        return ResponseEntity.ok("JobSeeker updated successfully.");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJobSeeker(@PathVariable Long id) {
        jobseekserv.deleteJobSeeker(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/page")
    public Page<JobSeeker> getPageJobSeeker(@RequestParam int page,@RequestParam int size)
    {
        return jobseekserv.getPageJobSeeker(page,size);
    }
    @GetMapping("/sort")
    public List<JobSeeker> sortByJobSeeker(){
        return jobseekserv.sortByJobSeeker();
    } 
}
