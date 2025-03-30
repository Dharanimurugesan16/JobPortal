package proj.example.dem.service;
import org.springframework.data.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import proj.example.dem.model.InterviewSchedule;
import proj.example.dem.repository.InterviewScheduleRepository;
import java.util.List;
@Service
public class InterviewScheduleService {
    @Autowired
    private InterviewScheduleRepository interviewScheduleRepository;
    public List<InterviewSchedule> getAllSchedules() {
        return interviewScheduleRepository.findAll();
    }
    public InterviewSchedule getScheduleById(Long id) {
        return interviewScheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview Schedule not found with id: " + id));
    }
    public InterviewSchedule createSchedule(InterviewSchedule schedule) {
        return interviewScheduleRepository.save(schedule);
    }
    public InterviewSchedule updateSchedule(Long id, InterviewSchedule updatedSchedule) {
        InterviewSchedule existingSchedule = getScheduleById(id); 
        existingSchedule.setScheduledDate(updatedSchedule.getScheduledDate());
        existingSchedule.setInterviewMode(updatedSchedule.getInterviewMode());
        existingSchedule.setMeetingLink(updatedSchedule.getMeetingLink());
        return interviewScheduleRepository.save(existingSchedule);
    }
    public void deleteSchedule(Long id) {
        InterviewSchedule existingSchedule = getScheduleById(id); // Ensure schedule exists
        interviewScheduleRepository.delete(existingSchedule);
    }
    public Page<InterviewSchedule> getPageInterviewSchedule(int page,int size){
        Pageable pageable=PageRequest.of(page,size,Sort.by("interviewMode").ascending());
        return interviewScheduleRepository.findAll(pageable);
    }  
    public List<InterviewSchedule>sortByInterviewSchedule(){
          return interviewScheduleRepository.findAll(Sort.by("interviewMode").ascending());
    }
}
