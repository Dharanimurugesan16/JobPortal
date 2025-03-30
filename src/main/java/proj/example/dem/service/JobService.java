package proj.example.dem.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import proj.example.dem.model.Company;
import proj.example.dem.model.Job;
import proj.example.dem.repository.JobRepository;

@Service
public class JobService {
    @Autowired
    private JobRepository jobRepository;

    public boolean existsByCompanyAndLocationAndTitleAndDescription(Company company, String location, String title, String description) {
        return jobRepository.existsByCompanyAndLocationAndTitleAndDescription(company, location, title, description);
    }

    public List<Job> getJobsByLocation(String location) {
        return jobRepository.findByLocation(location);
    }

    public List<Job> getJobByTitle(String title) {
        return jobRepository.findByJobTitle(title);
    }
    public Job createJob(Job job) {
        return jobRepository.save(job);
    }
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job getJobById(Long id) {
        return jobRepository.findById(id).orElse(null);
    }

    public void updateJob(Long id, Job jobDetails) {
        if (jobRepository.existsById(id)) {
            jobDetails.setId(id);  // Ensure ID remains the same
            jobRepository.save(jobDetails);
        }
    }

    public void deleteJob(Long id) {
        if (jobRepository.existsById(id)) {
            jobRepository.deleteById(id);
        }
    }
    public Page<Job> getPageJob(int page,int size){
        Pageable pageable=PageRequest.of(page,size,Sort.by("title").ascending());
        return jobRepository.findAll(pageable);
    } 
    
    public List<Job>sortByJob(){
       
          return jobRepository.findAll(Sort.by("title").ascending());
    }
    public boolean existsByCompanyAndLocationAndTitle(Company company, String location, String title) {
        return jobRepository.existsByCompanyAndLocationAndTitle(company, location, title);
    }
    public boolean existsById(Long id) {
        return jobRepository.existsById(id);
    }
}

