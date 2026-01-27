package com.example.demo.services;

import com.example.demo.models.usersessions;
import com.example.demo.models.users;

import java.util.List;

public interface usersessionsservice {

    usersessions createSession(usersessions session);

    usersessions updateSession(Integer id, usersessions session);

    usersessions getSessionById(Integer id);

    usersessions getSessionByToken(String token);

    List<usersessions> getSessionsByUser(users user);

    List<usersessions> getAllSessions();

    void deleteSession(Integer id);

    usersessions logoutSession(String sessionToken);
}
