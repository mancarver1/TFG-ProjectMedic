package com.ProjecMedic.ProjecMedic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.ProjecMedic.ProjecMedic.Model.User.UserModel;
import com.ProjecMedic.ProjecMedic.Model.User.UserService;

@SpringBootTest

public class UserTests {
	
	@Autowired
	private UserService s;

	//@Test
	//void addUser() {
		//UserModel user = new UserModel();
		//user.setUsername("Manuel");
		//user.setUsername("contraseña");
		//user.setUsername("email@email.com");
		//s.save(user);


	//}

	
}
