package com.ProjecMedic.ProjecMedic.Model.Question;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface QuestionRepository extends CrudRepository<QuestionModel,Integer>{

	@Query("SELECT c FROM QuestionModel c WHERE c.type = :type")
	List<QuestionModel> findByType(@Param("type") int type);
	
	@Query("SELECT c FROM QuestionModel c WHERE c.viewId = :viewId")
	List<QuestionModel> findByViewID(@Param("viewId") int viewId);
	
	@Query("SELECT c FROM QuestionModel c")
	List<QuestionModel> findAllQuestion();
	
}
