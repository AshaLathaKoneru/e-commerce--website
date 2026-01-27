package com.example.demo.services;

import com.example.demo.models.systemsettings;

import java.util.List;

public interface systemsettingsservice {

    systemsettings createSetting(systemsettings setting);

    systemsettings updateSetting(Integer id, systemsettings setting);

    systemsettings getSettingById(Integer id);

    systemsettings getSettingByKey(String settingKey);

    List<systemsettings> getAllSettings();

    List<systemsettings> getActiveSettings();
}
