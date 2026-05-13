package com.ProjecMedic.ProjecMedic.Model.Theme;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ProjecMedic.ProjecMedic.Model.Trials.TrialModel;
@Repository
public interface ThemeRepository extends CrudRepository<ThemeModel,Integer>{


		
}
