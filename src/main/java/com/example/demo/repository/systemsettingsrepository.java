package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.systemsettings;

import java.util.Optional;
import java.util.List;

@Repository
public interface systemsettingsrepository extends JpaRepository<systemsettings, Integer> {

    Optional<systemsettings> findBySettingKey(String settingKey);

    List<systemsettings> findByIsActive(Boolean isActive);

    boolean existsBySettingKey(String settingKey);
}
