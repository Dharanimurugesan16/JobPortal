 package proj.example.dem.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;


@Entity
public class JobApplication {

    @Id
    private long id;
    private String company;
    private String status;
    private LocalDate applicationDate;
    private String resumeUrl;
    private String coverLetter;
    private String notes;
    
    @ManyToOne
    @JoinColumn(name = "job_seeker_id")
    @JsonBackReference
    private JobSeeker jobSeeker;

    @ManyToOne
    @JoinColumn(name = "job_id") 
    @JsonBackReference("job-jobapp")
    private Job job;

    @OneToOne(mappedBy = "jobApplication", cascade = CascadeType.ALL)
    @JsonManagedReference("jobapp-interview")
    private InterviewSchedule interviewSchedule;
    
    @OneToOne(mappedBy = "jobApplication", cascade = CascadeType.ALL)
    @JsonManagedReference("jobapp-aimatch")
    private AIMatchingScore aiMatchingScore;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(LocalDate applicationDate) {
        this.applicationDate = applicationDate;
    }

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    public String getCoverLetter() {
        return coverLetter;
    }

    public void setCoverLetter(String coverLetter) {
        this.coverLetter = coverLetter;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public JobSeeker getJobSeeker() {
        return jobSeeker;
    }

    public void setJobSeeker(JobSeeker jobSeeker) {
        this.jobSeeker = jobSeeker;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public InterviewSchedule getInterviewSchedule() {
        return interviewSchedule;
    }

    public void setInterviewSchedule(InterviewSchedule interviewSchedule) {
        this.interviewSchedule = interviewSchedule;
    }
}
