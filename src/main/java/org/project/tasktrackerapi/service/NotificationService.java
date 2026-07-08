package org.project.tasktrackerapi.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    @Async
    public void sendTaskCreatedNotification(Long userId, String taskTitle) {
        System.out.println("Start sending notification for user " + userId);

        try {
            Thread.sleep(3000);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Notification sending was interrupted", exception);
        }

        System.out.println("Notification sent to user " + userId + " about task: " + taskTitle);
    }
}
