package com.example.demo.serviceimpl;

import java.util.List;

import com.example.demo.models.useraddress;
import com.example.demo.models.users;
import com.example.demo.services.userrolesservice;

public abstract class userroles implements userrolesservice {

	@Override
	public com.example.demo.models.userroles createRole(com.example.demo.models.userroles role) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.models.userroles updateRole(Integer id, com.example.demo.models.userroles role) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public useraddress getRoleById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<com.example.demo.models.userroles> getRolesByUser(users user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<com.example.demo.models.userroles> getAllRoles() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteRole(Integer id) {
		// TODO Auto-generated method stub

	}

}
