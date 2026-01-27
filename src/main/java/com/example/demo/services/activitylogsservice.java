package com.example.demo.services;

import java.util.List;
import com.example.demo.models.activitylogs;

public interface activitylogsservice {

    // Save activity log
    activitylogs saveActivity(activitylogs activitylogs);

    // Get all activity logs
    List<activitylogs> getAllActivityLogs();

    // Get activity log by id
    activitylogs getActivityLogById(Long id);

    // Delete activity log
    void deleteActivityLog(Long id);
}
 