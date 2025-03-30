package proj.example.dem.model;

import jakarta.persistence.*;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
public class InterviewSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate scheduledDate;
    private String interviewMode;  
    private String meetingLink; 
    
    @OneToOne
    @JoinColumn(name = "job_application_id", unique = true)
    @JsonBackReference("jobapp-interview")
    private JobApplication jobApplication;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public LocalDate getScheduledDate() {
        return scheduledDate;
    }

    public void setScheduledDate(LocalDate scheduledDate) {
        this.scheduledDate = scheduledDate;
    }

    public String getInterviewMode() {
        return interviewMode;
    }

    public void setInterviewMode(String interviewMode) {
        if (!interviewMode.equalsIgnoreCase("VIRTUAL") && !interviewMode.equalsIgnoreCase("IN_PERSON")) {
            throw new IllegalArgumentException("Invalid interview mode. Use 'VIRTUAL' or 'IN_PERSON'.");
        }
        this.interviewMode = interviewMode.toUpperCase();  // Store in uppercase for consistency
    }

    public String getMeetingLink() {
        return meetingLink;
    }

    public void setMeetingLink(String meetingLink) {
        this.meetingLink = meetingLink;
    }
}
