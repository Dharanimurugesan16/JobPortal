package proj.example.dem.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class AIMatchingScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int matchScore; // AI match score as an integer percentage
    private String missingSkills; // Comma-separated skills the candidate lacks
    private String suggestedCourses; // Courses recommended for skill improvement

    @OneToOne
    @JoinColumn(name = "job_application_id", nullable = false, unique = true)
    @JsonBackReference("jobapp-aimatch")
    private JobApplication jobApplication;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getMatchScore() {
        return matchScore;
    }

    public void setMatchScore(int matchScore) {
        this.matchScore = matchScore;
    }

    public String getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(String missingSkills) {
        this.missingSkills = missingSkills;
    }

    public String getSuggestedCourses() {
        return suggestedCourses;
    }

    public void setSuggestedCourses(String suggestedCourses) {
        this.suggestedCourses = suggestedCourses;
    }

    public JobApplication getJobApplication() {
        return jobApplication;
    }

    public void setJobApplication(JobApplication jobApplication) {
        this.jobApplication = jobApplication;
    }
}
