package com.ProjecMedic.ProjecMedic.Model.Trials;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;

import com.ProjecMedic.ProjecMedic.Model.Question.QuestionModel;
import com.ProjecMedic.ProjecMedic.Model.TrialQuestion.TrialQuestionModel;

@Service
public class TrialService {

	@Autowired
	private TrialRepository user;
	

	public void save(TrialModel us) {
		user.save(us);
	}
	
	public TrialModel findById(Integer id) {
		return user.findById(id).get();
	}
		
	public List<TrialModel> getAllFromUser(Long id){
		
		return user.findByType(id);
	}
	public List<TrialModel> findAll() {
		List<TrialModel> a = new ArrayList<>();
		Streamable.of(user.findAll()).forEach(a::add);
		return a;

	}
}
