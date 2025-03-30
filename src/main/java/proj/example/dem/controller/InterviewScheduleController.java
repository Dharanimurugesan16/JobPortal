package proj.example.dem.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import proj.example.dem.model.InterviewSchedule;
import proj.example.dem.service.InterviewScheduleService;
import java.util.List;
@RestController
@RequestMapping("/api/interview-schedules")
public class InterviewScheduleController {
    @Autowired
    private InterviewScheduleService interviewScheduleService;
    @GetMapping("/get")
    public List<InterviewSchedule> getAllSchedules() {
        return interviewScheduleService.getAllSchedules();
    }
    @GetMapping("/{id}")
    public ResponseEntity<InterviewSchedule> getScheduleById(@PathVariable Long id) {
        InterviewSchedule schedule = interviewScheduleService.getScheduleById(id);
        if (schedule != null) {
            return ResponseEntity.ok(schedule);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @PostMapping("/post")
    public ResponseEntity<InterviewSchedule> createSchedule(@RequestBody InterviewSchedule schedule) {
        InterviewSchedule newSchedule = interviewScheduleService.createSchedule(schedule);
        return ResponseEntity.ok(newSchedule);
    }
    @PutMapping("/{id}")
    public ResponseEntity<InterviewSchedule> updateSchedule(@PathVariable Long id, @RequestBody InterviewSchedule updatedSchedule) {
        try {
            InterviewSchedule schedule = interviewScheduleService.updateSchedule(id, updatedSchedule);
            return ResponseEntity.ok(schedule);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Long id) {
        try {
            interviewScheduleService.deleteSchedule(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
     @GetMapping("/page")
    public Page<InterviewSchedule> getPageInterviewSchedule(@RequestParam int page, @RequestParam int size) {
        return interviewScheduleService.getPageInterviewSchedule(page, size);
    }
    @GetMapping("/sort")
    public List<InterviewSchedule> sortByInterviewSchedule() {
        return interviewScheduleService.sortByInterviewSchedule();
    }
}
