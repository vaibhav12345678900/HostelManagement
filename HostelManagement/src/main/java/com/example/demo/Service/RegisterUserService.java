package com.example.demo.Service;



import java.util.List;

import com.example.demo.Entity.MyUserInfo;

public interface RegisterUserService {

	void registerNormalUsers(MyUserInfo info);
	List<MyUserInfo> getAllRegisteredUsers();
}
