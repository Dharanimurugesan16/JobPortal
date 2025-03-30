package proj.example.dem.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import proj.example.dem.model.JobApplication;
import proj.example.dem.model.Job;
import proj.example.dem.model.*;
import proj.example.dem.repository.JobApplicationRepository;
@Service
public class JobApplicationService {
    @Autowired
    private JobApplicationRepository jobapprepo;
    
    public List<JobApplication> getApplicationsByStatus(String status) {
        return jobapprepo.findByStatus(status);
    }
    public JobApplication createJobApplication(JobApplication jobApp) {
        return jobapprepo.save(jobApp);
    }
    public List<JobApplication> getAllJobApplications() {
        return jobapprepo.findAll();
    }

    public JobApplication getJobApplicationById(Long id) {
        return jobapprepo.findById(id).orElse(null);
    }


    public JobApplication updateJobApplication(Long id, JobApplication jobapp) {
    {
        jobapp.setId(id);
        return jobapprepo.save(jobapp);
    }
    }

    public void deleteJobApplication(Long id) {
        jobapprepo.deleteById(id);
    }
    public Page<JobApplication> getPageApplications(int page,int size){
        Pageable pageable=PageRequest.of(page,size,Sort.by("jobSeeker").ascending());
        return jobapprepo.findAll(pageable);
    } 
    
    public List<JobApplication>sortByApplications(){
       
          return jobapprepo.findAll(Sort.by("jobSeeker").ascending());
    }
    public boolean existsById(Long id) {
        return jobapprepo.existsById(id);
    }
    public boolean existsByJobSeekerAndJobAndCompany(JobSeeker jobSeeker, Job job, Company company) {
        return jobapprepo.existsByJobSeekerAndJobAndCompany(jobSeeker, job, company);
    }
}
