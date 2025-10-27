package com.dhg.springboot.demosecurity.dao;

import com.dhg.springboot.demosecurity.entity.Role;

public interface RoleDao {

	public Role findRoleByName(String theRoleName);
	
}
