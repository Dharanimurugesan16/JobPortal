package proj.example.dem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import proj.example.dem.model.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
