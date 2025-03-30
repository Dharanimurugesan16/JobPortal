package proj.example.dem.model;

import jakarta.persistence.*;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
public class Notification {

    public static final String JOB_APPLICATION_UPDATE = "JOB_APPLICATION_UPDATE";
    public static final String INTERVIEW_SCHEDULED = "INTERVIEW_SCHEDULED";
    public static final String INTERVIEW_CANCELLED = "INTERVIEW_CANCELLED";
    public static final String JOB_POST_APPROVED = "JOB_POST_APPROVED";
    public static final String JOB_APPLICATION_RECEIVED = "JOB_APPLICATION_RECEIVED";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String messageType;
    private LocalDate timestamp;
    
    @ManyToOne
    @JoinColumn(name = "job_seeker_id", nullable = false)
    @JsonBackReference("jobseeker-notification")
    private JobSeeker jobSeeker;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    } 
    public JobSeeker getJobSeeker() {
        return jobSeeker;
    }

    public void setJobSeeker(JobSeeker jobSeeker) {
        this.jobSeeker = jobSeeker;
    }
    public LocalDate getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDate timestamp) {
        this.timestamp = timestamp;
    }
}
