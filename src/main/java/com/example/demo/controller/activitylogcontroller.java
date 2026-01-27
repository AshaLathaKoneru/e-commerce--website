package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.models.activitylogs;
import com.example.demo.services.activitylogsservice;

@RestController
@RequestMapping("/api/activitylogs")
public class activitylogcontroller {

    @Autowired
    private activitylogsservice activitylogsservice;

    // CREATE activity log
    @PostMapping
    public activitylogs createActivity(@RequestBody activitylogs activitylogs) {
        return activitylogsservice.saveActivity(activitylogs);
    }

    // GET all activity logs
    @GetMapping
    public List<activitylogs> getAllActivityLogs() {
        return activitylogsservice.getAllActivityLogs();
    }

    // GET activity log by ID
    @GetMapping("/{id}")
    public activitylogs getActivityLogById(@PathVariable Long id) {
        return activitylogsservice.getActivityLogById(id);
    }

    // DELETE activity log
    @DeleteMapping("/{id}")
    public String deleteActivityLog(@PathVariable Long id) {
        activitylogsservice.deleteActivityLog(id);
        return "Activity log deleted successfully";
    }
}
