package com.ProjecMedic.ProjecMedic.Model.TrialQuestion;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ProjecMedic.ProjecMedic.Model.Trials.TrialModel;
@Repository
public interface TrialQuestionRepository extends CrudRepository<TrialQuestionModel,Integer>{

	
	@Query("SELECT c FROM TrialQuestionModel c WHERE c.trial = :type")
	List<TrialQuestionModel> findByType(@Param("type") Integer type);
	
}
