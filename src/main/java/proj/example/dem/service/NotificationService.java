package proj.example.dem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import proj.example.dem.model.Notification;
import proj.example.dem.repository.NotificationRepository;

import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    // Get all notifications
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    // Get a specific notification by ID (without Optional)
    public Notification getNotificationById(Long id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + id));
    }

    // Create a new notification
    public Notification createNotification(Notification notification) {
        return notificationRepository.save(notification);
    }

    // Update an existing notification
    public Notification updateNotification(Long id, Notification updatedNotification) {
        Notification existingNotification = getNotificationById(id); // Ensure the notification exists
        existingNotification.setMessageType(updatedNotification.getMessageType());
        existingNotification.setTimestamp(updatedNotification.getTimestamp());
        existingNotification.setJobSeeker(updatedNotification.getJobSeeker());
        return notificationRepository.save(existingNotification);
    }

    // Delete a notification
    public void deleteNotification(Long id) {
        Notification existingNotification = getNotificationById(id); // Ensure the notification exists
        notificationRepository.delete(existingNotification);
    }
}
