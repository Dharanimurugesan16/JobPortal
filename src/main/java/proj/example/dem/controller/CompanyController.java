package proj.example.dem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import proj.example.dem.model.Company;
import proj.example.dem.service.CompanyService;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @GetMapping("/get")
    public List<Company> getAllCompanies() {
        return companyService.getAllCompanies();
    }
    @GetMapping("/industry/{industryType}")
    public List<Company> getCompaniesByIndustry(@PathVariable String industryType) {
        return companyService.getCompaniesByIndustryType(industryType);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getCompanyById(@PathVariable Long id) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("Invalid company ID. It must be a positive number.");
        }
        Company company = companyService.getCompanyById(id);
        return company != null ? ResponseEntity.ok(company) 
                               : ResponseEntity.badRequest().body("Company with ID " + id + " not found.");
    }

    @PostMapping("/post")
    public ResponseEntity<?> createCompany(@RequestBody Company company) {
        
        if (company.getId() != 0) {
            return ResponseEntity.badRequest().body("Do not provide an ID. It will be auto-generated.");
        }

        
        String validationError = validateCompany(company);
        if (validationError != null) {
            return ResponseEntity.badRequest().body(validationError);
        }

        
        if (companyService.existsByName(company.getName())) {
            return ResponseEntity.badRequest().body("A company with this name already exists.");
        }

        Company savedCompany = companyService.createCompany(company);
        return ResponseEntity.ok("Company added successfully! ID: " + savedCompany.getId());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCompany(@PathVariable Long id, @RequestBody Company companyDetails) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("Invalid company ID. It must be a positive number.");
        }

        
        if (!companyService.existsById(id)) {
            return ResponseEntity.badRequest().body("Company with ID " + id + " does not exist.");
        }

        String validationError = validateCompany(companyDetails);
        if (validationError != null) {
            return ResponseEntity.badRequest().body(validationError);
        }

        companyService.updateCompany(id, companyDetails);
        return ResponseEntity.ok("Company with ID " + id + " updated successfully.");
    }
     @GetMapping("/page")
    public Page<Company> getPageCompanies(@RequestParam int page, @RequestParam int size) {
        return companyService.getPageCompanies(page, size);
    }

    @GetMapping("/sort")
    public List<Company> sortByCompanies() {
        return companyService.sortByCompanies();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCompany(@PathVariable Long id) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("Invalid company ID. It must be a positive number.");
        }

        
        if (!companyService.existsById(id)) {
            return ResponseEntity.badRequest().body("Company with ID " + id + " does not exist.");
        }

        companyService.deleteCompany(id);
        return ResponseEntity.ok("Company with ID " + id + " deleted successfully.");
    }

    private String validateCompany(Company company) {
        if (company.getName() == null || company.getName().trim().isEmpty()) {
            return "Company name cannot be empty.";
        }
        if (company.getLocation() == null || company.getLocation().trim().isEmpty()) {
            return "Location cannot be empty.";
        }
        if (company.getIndustrytype() == null || company.getIndustrytype().trim().isEmpty()) {
            return "Industry type cannot be empty.";
        }
        if (company.getDescription() == null || company.getDescription().trim().isEmpty()) {
            return "Description cannot be empty.";
        }
       
        return null;
    }
}