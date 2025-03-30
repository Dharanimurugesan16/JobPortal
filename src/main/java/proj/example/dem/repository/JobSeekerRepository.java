package proj.example.dem.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import proj.example.dem.model.JobSeeker;
@Repository
public interface JobSeekerRepository extends JpaRepository<JobSeeker, Long> {
    @Query("SELECT j FROM JobSeeker j WHERE j.skills LIKE %:skill%")
    List<JobSeeker> findBySkill(@Param("skill") String skill);
}
