package com.ProjecMedic.ProjecMedic.Model.View;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ProjecMedic.ProjecMedic.Model.Trials.TrialModel;
@Repository
public interface ViewRepository extends CrudRepository<ViewModel,Integer>{


	@Query("SELECT c FROM ViewModel c WHERE c.theme = :theme")
	List<ViewModel> findByTheme(@Param("theme") String theme);
		
}
