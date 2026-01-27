package com.example.demo.serviceimpl;

import java.util.List;

import com.example.demo.models.users;
import com.example.demo.services.usersessionsservice;

public class usersessions implements usersessionsservice {

	@Override
	public com.example.demo.models.usersessions createSession(com.example.demo.models.usersessions session) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.models.usersessions updateSession(Integer id,
			com.example.demo.models.usersessions session) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.models.usersessions getSessionById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.models.usersessions getSessionByToken(String token) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<com.example.demo.models.usersessions> getSessionsByUser(users user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<com.example.demo.models.usersessions> getAllSessions() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteSession(Integer id) {
		// TODO Auto-generated method stub

	}

	@Override
	public com.example.demo.models.usersessions logoutSession(String sessionToken) {
		// TODO Auto-generated method stub
		return null;
	}

}
