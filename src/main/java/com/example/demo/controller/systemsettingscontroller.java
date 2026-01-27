package com.example.demo.controller;

import com.example.demo.models.systemsettings;
import com.example.demo.services.systemsettingsservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system-settings")
public class systemsettingscontroller {

    private final systemsettingsservice systemSettingsService;

    public systemsettingscontroller(systemsettingsservice systemSettingsService) {
        this.systemSettingsService = systemSettingsService;
    }

    // 1️⃣ Create setting
    @PostMapping("/create")
    public ResponseEntity<systemsettings> createSetting(
            @RequestBody systemsettings setting) {

        return ResponseEntity.ok(
                systemSettingsService.createSetting(setting)
        );
    }

    // 2️⃣ Update setting
    @PutMapping("/{id}")
    public ResponseEntity<systemsettings> updateSetting(
            @PathVariable Integer id,
            @RequestBody systemsettings setting) {

        return ResponseEntity.ok(
                systemSettingsService.updateSetting(id, setting)
        );
    }

    // 3️⃣ Get all settings
    @GetMapping("/all")
    public ResponseEntity<List<systemsettings>> getAllSettings() {
        return ResponseEntity.ok(
                systemSettingsService.getAllSettings()
        );
    }

    // 4️⃣ Get active settings
    @GetMapping("/active")
    public ResponseEntity<List<systemsettings>> getActiveSettings() {
        return ResponseEntity.ok(
                systemSettingsService.getActiveSettings()
        );
    }

    // 5️⃣ Get setting by ID
    @GetMapping("/{id}")
    public ResponseEntity<systemsettings> getSettingById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                systemSettingsService.getSettingById(id)
        );
    }

    // 6️⃣ Get setting by key
    @GetMapping("/key/{settingKey}")
    public ResponseEntity<systemsettings> getSettingByKey(
            @PathVariable String settingKey) {

        return ResponseEntity.ok(
                systemSettingsService.getSettingByKey(settingKey)
        );
    }
}
