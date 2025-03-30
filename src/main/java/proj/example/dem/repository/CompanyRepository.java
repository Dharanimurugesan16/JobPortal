package proj.example.dem.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import proj.example.dem.model.Company;
public interface CompanyRepository extends JpaRepository<Company,Long> {  

    @Query("SELECT c FROM Company c WHERE c.industrytype = :industrytype")
    List<Company> findByIndustryType(@Param("industrytype") String industrytype);
    
    boolean existsByName(String name);
} 





