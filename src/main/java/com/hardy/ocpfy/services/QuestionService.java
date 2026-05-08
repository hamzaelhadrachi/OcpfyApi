package com.hardy.ocpfy.services;

import java.io.InputStream;
import java.util.List;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.hardy.ocpfy.model.Question;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Service
public class QuestionService {

	public List<Question> loadQuestions(){
		try {
			ObjectMapper mapper = new ObjectMapper();
			InputStream is = new ClassPathResource("questions.json").getInputStream();
			
			return mapper.readValue(is, new TypeReference<List<Question>>() {});
		}catch (Exception e) {
            throw new RuntimeException("Failed to load questions", e);
        }
	}
	
}
