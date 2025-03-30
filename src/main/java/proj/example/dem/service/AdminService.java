package proj.example.dem.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import proj.example.dem.model.Admin;
import proj.example.dem.repository.AdminRepository;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;
    
    public Admin createAdmin(Admin admin) {
        return adminRepository.save(admin);
    }
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    public Admin getAdminById(Integer id) {
        return adminRepository.findById(id).orElse(null);
    }
    
    public Admin updateAdmin(Integer id, Admin adminDetails) {
    {
        adminDetails.setId(id);
        return adminRepository.save(adminDetails);
    }
    }
    public void deleteAdmin(Integer id) {
        adminRepository.deleteById(id);
    }
   
}
