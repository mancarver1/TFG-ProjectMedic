package com.ProjecMedic.ProjecMedic.Model.Question;


import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class QuestionModel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	public String question;
	
	private String answer1;
	
	private String answer2;
	private String answer3;

	private String answer4;
	
	private String code;

public List<String> correct;

private Integer type;


public int viewId;
	
	public Integer isType() {
	return type;
}

public void setType(Integer type) {
	this.type = type;
}

	public void setBuena(List<String> buena) {
	this.correct = buena;
}

	public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public List<String> getBuena() {
	return correct;
}

	public String getPregunta() {
		return question;
	}

	public void setPregunta(String pregunta) {
		this.question = pregunta;
	}

	public String getRespuesta1() {
		return answer1;
	}

	public void setRespuesta1(String respuesta1) {
		this.answer1 = respuesta1;
	}

	public String getRespuesta2() {
		return answer2;
	}

	public void setRespuesta2(String respuesta2) {
		this.answer2 = respuesta2;
	}

	public String getRespuesta3() {
		return answer3;
	}

	public void setRespuesta3(String respuesta3) {
		this.answer3 = respuesta3;
	}

	public String getRespuesta4() {
		return answer4;
	}

	public void setRespuesta4(String respuesta4) {
		this.answer4 = respuesta4;
	}

	public String getCodigo() {
		return code;
	}

	public void setCodigo(String codigo) {
		this.code = codigo;
	}

	public int getViewId() {
		return viewId;
	}

	public void setViewId(int viewId) {
		this.viewId = viewId;
	}
	

}
