package com.example.demo.services;

import java.util.List;

import com.example.demo.models.users;

public interface usersservice {
	public String adduser(users l);
	public String deleteuser( String email);
	public String updateuser(users l,String email);
	public users getbyemail(String email);
	public List<users>getallusers();
	public String adddata(users c);
}
