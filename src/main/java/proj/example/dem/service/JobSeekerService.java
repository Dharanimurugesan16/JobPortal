package proj.example.dem.service;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import proj.example.dem.model.JobSeeker;
import proj.example.dem.repository.JobSeekerRepository;

@Service
public class JobSeekerService {
@Autowired
    private JobSeekerRepository jobseekrepo;
    public List<JobSeeker> getJobSeekersBySkills(List<String> skills) {
        List<JobSeeker> result = new ArrayList<>();
        for (String skill : skills) {
            result.addAll(jobseekrepo.findBySkill(skill));
        }
        return result;
    }
    
    public JobSeeker createJobSeeker(JobSeeker jb) {
        return jobseekrepo.save(jb);
    }
    public List<JobSeeker> getAllJobSeekers() {
        return jobseekrepo.findAll();
    }

    public JobSeeker getJobSeekerById(Long id) {
        return jobseekrepo.findById(id).orElse(null);
    }
    
    public JobSeeker updateJobSeeker(Long id, JobSeeker jbsdetails) {
    {
        jbsdetails.setId(id);
        return jobseekrepo.save(jbsdetails);
    }
    }
    public void deleteJobSeeker(Long id) {
        jobseekrepo.deleteById(id);
    }
    public Page<JobSeeker> getPageJobSeeker(int page,int size){
        Pageable pageable=PageRequest.of(page,size,Sort.by("name").ascending());
        return jobseekrepo.findAll(pageable);
    } 
    
    public List<JobSeeker>sortByJobSeeker(){
       return jobseekrepo.findAll(Sort.by("name").ascending());
    }
    
}
