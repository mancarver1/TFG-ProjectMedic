package com.ProjecMedic.ProjecMedic.Model.Trials;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ProjecMedic.ProjecMedic.Model.Question.QuestionModel;

@Repository
public interface TrialRepository extends CrudRepository<TrialModel,Integer>{

	
	@Query("SELECT c FROM TrialModel c WHERE c.userId = :type")
	List<TrialModel> findByType(@Param("type") Long type);
	
	
}
