package com.ProjecMedic.ProjecMedic.Model.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;

@Service
public class UserService {

	@Autowired
	private UserRepository user;

	public void save(UserModel us) {
	    UserModel ret = new UserModel();
	    
	    // Si el usuario tiene un ID diferente a -1 (es decir, es un usuario existente)
	    if(us.getId() != 0) {
	        ret = user.findById(us.getId()).get();
	    }

	    // Si el usuario es nuevo (ID igual a -1)
	    if (us.getId() == 0) {
	        ret.setIsAdmin(false);
	        ret.setCreatedDate(LocalDate.now());
	        ret.setTotalTrials((long) 0);  // Asegúrate de que se inicie en 0
	    }

	    // Setea los otros campos, tanto para usuarios nuevos como existentes
	    ret.setUsername(us.getUsername());
	    ret.setEmail(us.getEmail());
	    ret.setCont(us.getCont());
	    
	    // Guarda el usuario
	    user.save(ret);
	}



	public List<UserModel> findAll() {
		List<UserModel> a = new ArrayList<>();
		Streamable.of(user.findAll()).forEach(a::add);
		return a;
	}

	public UserModel findById(Integer id) {
		return user.findById(id).get();
	}

	public void deleteById(Integer id) {
		user.deleteById(id);
	}

}
