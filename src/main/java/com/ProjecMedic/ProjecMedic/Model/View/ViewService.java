package com.ProjecMedic.ProjecMedic.Model.View;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;

import com.ProjecMedic.ProjecMedic.Model.User.UserModel;
import com.ProjecMedic.ProjecMedic.Model.User.UserRepository;

@Service
public class ViewService {

	@Autowired
	private ViewRepository view;
	
	public List<ViewModel> findAll() {
		List<ViewModel> a = new ArrayList<>();
		Streamable.of(view.findAll()).forEach(a::add);
		return a;
	}

	public ViewModel findById(Integer id) {
		
		return view.findById(id).get();
	}
	

	public List<ViewModel> findAllByTheme(String theme) {
		List<ViewModel> a = view.findByTheme(theme);
		
		return a;
	}

	public void save(ViewModel views) {
		
		view.save(views);
	}
	public void deleteById(Integer id) {
	
		
		view.deleteById(id);
	}
}
