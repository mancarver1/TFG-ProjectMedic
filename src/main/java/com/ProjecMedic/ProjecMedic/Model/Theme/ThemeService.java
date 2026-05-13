package com.ProjecMedic.ProjecMedic.Model.Theme;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;

import com.ProjecMedic.ProjecMedic.Model.User.UserModel;
import com.ProjecMedic.ProjecMedic.Model.User.UserRepository;

@Service
public class ThemeService {

	@Autowired
	private ThemeRepository view;
	
	public List<ThemeModel> findAll() {
		List<ThemeModel> a = new ArrayList<>();
		Streamable.of(view.findAll()).forEach(a::add);
		return a;
	}

	public ThemeModel findById(Integer id) {
		
		return view.findById(id).get();
	}
	


	public void save(ThemeModel views) {
		view.save(views);
	}
	public void deleteById(Integer id) {
	
		
		view.deleteById(id);
	}
}
