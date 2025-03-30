package proj.example.dem.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import proj.example.dem.model.Admin;

public interface AdminRepository extends JpaRepository<Admin,Integer> {
    
}
