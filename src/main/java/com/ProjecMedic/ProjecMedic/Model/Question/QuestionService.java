package com.ProjecMedic.ProjecMedic.Model.Question;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;

@Service
public class QuestionService {

	@Autowired
	private QuestionRepository questionRepository;

	public void save(QuestionModel us) {
		questionRepository.save(us);
	}

	public List<QuestionModel> findAll() {
		List<QuestionModel> a = new ArrayList<>();
		Streamable.of(questionRepository.findAll()).forEach(a::add);
		return a;
	}

	public QuestionModel findById(Integer id) {
		return questionRepository.findById(id).get();
	}

	public void deleteById(Integer id) {
		questionRepository.deleteById(id);
	}

	public QuestionModel eleccion1() {
		List<QuestionModel> h = (List<QuestionModel>) questionRepository.findAll();

		QuestionModel theOne = h.get((int) (Math.floor(Math.random() * (h.size() - 1))));
		return theOne;

	}

	public List<QuestionModel> eleccion5() {
		List<QuestionModel> h = questionRepository.findAllQuestion();
		Collections.shuffle(h);

		return h.subList(0, 5);

	}
	
	public List<QuestionModel> eleccion5Theme(List<Integer> theme) {
		List<QuestionModel> h = new ArrayList<>();
		for(Integer i = 0;i<theme.size(); i++) {
			h.addAll(questionRepository.findByViewID(theme.get(i)));
		}
		Collections.shuffle(h);

		return h.subList(0, 5);

	}

}
