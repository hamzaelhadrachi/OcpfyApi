package com.hardy.ocpfy.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.hardy.ocpfy.model.Question;
import com.hardy.ocpfy.services.QuestionService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/exam/v1")
public class ExamController {
	
	private final QuestionService qService;
	
	
	
	public ExamController(QuestionService qService) {
		this.qService = qService;
	}

	private Question q;
	
	@GetMapping("/start")
	public String startExam(HttpSession session) {
		
		List<Question> questions = qService.loadQuestions();
		Collections.shuffle(questions);
        // Store in session
        session.setAttribute("questions", questions);
        session.setAttribute("currentIndex", 0);
        session.setAttribute("score", 0);
        session.setAttribute("userAnswers", new HashMap<Integer, List<String>>());
        
        return "redirect:/exam/v1/question";
	}
	
	@GetMapping("/question")
	public String getQuestion(HttpSession session, Model model) {
        List<Question> questions = (List<Question>) session.getAttribute("questions");
        int index = (int) session.getAttribute("currentIndex");

        Question q = questions.get(index);

        model.addAttribute("question", q);
        model.addAttribute("questionNumber", index + 1);
        model.addAttribute("totalQuestions", questions.size());

        return "question";
	}
	
    @PostMapping("/next")
    public String nextQuestion(@RequestParam(value = "answers", required = false) String[] answers, HttpSession session) {

        List<Question> questions = (List<Question>) session.getAttribute("questions");
        int index = (int) session.getAttribute("currentIndex");
        int score = (int) session.getAttribute("score");

        Question currentQ = questions.get(index);
        
    	Map<Integer, List<String>> userAnswers = (Map<Integer, List<String>>) session.getAttribute("userAnswers");

        List<String> userAnsList = (answers == null) ? new ArrayList<>() : Arrays.asList(answers);
            
        
        if (answers != null) {

            if (userAnsList.size() == currentQ.getCorrectAnswers().size() && currentQ.getCorrectAnswers().containsAll(userAnsList)) {
                score++;
            }
        }

        index++;
        userAnswers.put(currentQ.getId(), userAnsList);
        session.setAttribute("currentIndex", index);
        session.setAttribute("score", score);

        if (index >= questions.size()) {
            return "redirect:/exam/v1/result";
        }

        return "redirect:/exam/v1/question";
    }

    @GetMapping("/result")
    public String result(HttpSession session, Model model) {

        int score = (int) session.getAttribute("score");
        List<Question> questions = (List<Question>) session.getAttribute("questions");
        Map<Integer, List<String>> userAnswers =
                (Map<Integer, List<String>>) session.getAttribute("userAnswers");

        model.addAttribute("score", score);
        model.addAttribute("total", questions.size());
        model.addAttribute("questions", questions);
        model.addAttribute("userAnswers", userAnswers);

        return "result";
    }
	
}
