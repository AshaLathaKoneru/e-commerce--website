package com.example.demo.services;

import com.example.demo.models.users;

import java.util.List;

public interface userprofile {

    userprofile createProfile(userprofile profile);

    userprofile updateProfile(Integer id, userprofile profile);

    userprofile getProfileById(Integer id);

    userprofile getProfileByUser(users user);

    List<userprofile> getAllProfiles();

    void deleteProfile(Integer id);
}
