package proj.example.dem.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import proj.example.dem.model.Company;
import proj.example.dem.model.Job;
@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByLocation(String location);
    
    boolean existsByCompanyAndLocationAndTitle(Company company, String location, String title);

    @Query("SELECT j FROM Job j WHERE j.title = :title")
    List<Job> findByJobTitle(@Param("title") String title);

    boolean existsByCompanyAndLocationAndTitleAndDescription(Company company, String location, String title, String description);
}

