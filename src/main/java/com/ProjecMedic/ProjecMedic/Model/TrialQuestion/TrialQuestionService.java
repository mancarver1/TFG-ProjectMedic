package com.ProjecMedic.ProjecMedic.Model.TrialQuestion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;

import com.ProjecMedic.ProjecMedic.Model.Trials.TrialModel;
import com.ProjecMedic.ProjecMedic.Model.Trials.TrialRepository;
import com.ProjecMedic.ProjecMedic.Model.View.ViewModel;

@Service
public class TrialQuestionService {

	@Autowired
	private TrialQuestionRepository user;
	

	public void save(TrialQuestionModel us) {
		user.save(us);
	}
	
	public List<TrialQuestionModel> findAll() {
		List<TrialQuestionModel> a = new ArrayList<>();
		Streamable.of(user.findAll()).forEach(a::add);
		return a;

	}
public List<TrialQuestionModel> getAllFromTrial(Integer id){
		
		return user.findByType(id);
	}
}
