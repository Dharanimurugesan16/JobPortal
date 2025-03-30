package proj.example.dem.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;
import proj.example.dem.model.InterviewSchedule;
@Repository
public interface InterviewScheduleRepository extends JpaRepository<InterviewSchedule, Long> {

}