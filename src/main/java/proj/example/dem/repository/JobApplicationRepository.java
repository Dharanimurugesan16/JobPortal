package proj.example.dem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import proj.example.dem.model.Company;
import proj.example.dem.model.JobApplication;
import proj.example.dem.model.JobSeeker;
import proj.example.dem.model.Job;

public interface JobApplicationRepository extends JpaRepository<JobApplication,Long>{
    List<JobApplication> findByStatus(String status);

    boolean existsByJobSeekerAndJobAndCompany(JobSeeker jobSeeker, Job job, Company company);
} 
