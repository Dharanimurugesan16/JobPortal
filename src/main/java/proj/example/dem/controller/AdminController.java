package proj.example.dem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import proj.example.dem.model.Admin;
import proj.example.dem.service.AdminService;
import java.util.List;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    @Autowired
    private AdminService adminService;

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.com$";

    @GetMapping("/get")
    public List<Admin> getAllAdmins() {
        return adminService.getAllAdmins();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Admin> getAdminById(@PathVariable Integer id) {
        Admin admin = adminService.getAdminById(id);
        return admin != null ? ResponseEntity.ok(admin) : ResponseEntity.notFound().build();
    }

    @PostMapping("/post")
    public ResponseEntity<?> createAdmin(@RequestBody Admin admin) {
        String validationError = validateAdmin(admin);
        if (validationError != null) {
            return ResponseEntity.badRequest().body(validationError);
        }
        Admin savedAdmin = adminService.createAdmin(admin);
        return ResponseEntity.ok(savedAdmin);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAdmin(@PathVariable Integer id, @RequestBody Admin admin) {
        String validationError = validateAdmin(admin);
        if (validationError != null) {
            return ResponseEntity.badRequest().body(validationError);
        }
        adminService.updateAdmin(id, admin);
        return ResponseEntity.ok("Admin updated successfully.");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdmin(@PathVariable Integer id) {
        adminService.deleteAdmin(id);
        return ResponseEntity.noContent().build();
    }

    private String validateAdmin(Admin admin) {
        if (admin.getId() <= 0) {
            return "ID must be a positive integer.";
        }
        if (admin.getName() == null || admin.getName().trim().isEmpty()) {
            return "Name cannot be empty.";
        }
        if (admin.getEmail() == null || admin.getEmail().trim().isEmpty()) {
            return "Email cannot be empty.";
        }
        if (!Pattern.matches(EMAIL_REGEX, admin.getEmail())) {
            return "Invalid email format. Email must end with '.com'.";
        }
        return null;
    }
}
