package com.example.demo.services;

import com.example.demo.models.useraddress;
import com.example.demo.models.userroles;
import com.example.demo.models.users;

import java.util.List;

public interface userrolesservice {

    userroles createRole(userroles role);

    userroles updateRole(Integer id, userroles role);

    useraddress getRoleById(Integer id);

    List<userroles> getRolesByUser(users user);

    List<userroles> getAllRoles();

    void deleteRole(Integer id);

	useraddress saveAddress11(useraddress address);

	List<useraddress> getAddressesByUser(users user);

	void deleteAddress(Integer id);

	useraddress saveAddress1(useraddress address);

	useraddress saveAddress(useraddress address);
}
