package proj.example.dem.service;
 
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import proj.example.dem.model.Company;
import proj.example.dem.repository.CompanyRepository;
@Service
public class CompanyService {
    @Autowired
    private CompanyRepository comprepo;
    public List<Company> getCompaniesByIndustryType(String industrytype) {
        return comprepo.findByIndustryType(industrytype);
    }
    public Company createCompany(Company company) {
        return comprepo.save(company);
    }
    public List<Company> getAllCompanies() {
        return comprepo.findAll();
    }
    public Company getCompanyById(Long id) {
        return comprepo.findById(id).orElse(null);
    }
    public Company updateCompany(Long id, Company comp) {
    {
        comp.setId(id);
        return comprepo.save(comp);
    }
    }

    public void deleteCompany(Long id) {
        comprepo.deleteById(id);
    }
    public Page<Company> getPageCompanies(int page,int size){
        Pageable pageable=PageRequest.of(page,size,Sort.by("name").ascending());
        return comprepo.findAll(pageable);
    } 
    
    public List<Company>sortByCompanies(){
          return comprepo.findAll(Sort.by("name").ascending());
    }
    public boolean existsByName(String name) {
        return comprepo.existsByName(name);
    }
    public boolean existsById(Long id) { 
        return comprepo.existsById(id);
    }
    
    
    
}
