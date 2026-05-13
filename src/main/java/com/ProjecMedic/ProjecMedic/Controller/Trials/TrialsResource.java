package com.ProjecMedic.ProjecMedic.Controller.Trials;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.util.UriComponentsBuilder;

import com.ProjecMedic.ProjecMedic.Model.Question.QuestionModel;
import com.ProjecMedic.ProjecMedic.Model.Question.QuestionService;
import com.ProjecMedic.ProjecMedic.Model.Theme.ThemeModel;
import com.ProjecMedic.ProjecMedic.Model.Theme.ThemeService;
import com.ProjecMedic.ProjecMedic.Model.TrialQuestion.TrialQuestionModel;
import com.ProjecMedic.ProjecMedic.Model.TrialQuestion.TrialQuestionService;
import com.ProjecMedic.ProjecMedic.Model.Trials.TrialModel;
import com.ProjecMedic.ProjecMedic.Model.Trials.TrialService;
import com.ProjecMedic.ProjecMedic.Model.User.UserModel;
import com.ProjecMedic.ProjecMedic.Model.User.UserService;
import com.ProjecMedic.ProjecMedic.Model.View.ViewModel;
import com.ProjecMedic.ProjecMedic.Model.View.ViewService;

import jakarta.servlet.http.HttpSession;

@Controller
public class TrialsResource {

	@Autowired

	private QuestionService questionServiceService;

	@Autowired
	private UserService userService;

	@Autowired

	private TrialQuestionService trialQuestionService;

	@Autowired
	private TrialService trialService;

	@Autowired
	private ThemeService themeService;

	@Autowired
	private ViewService viewService;

	@GetMapping(value = "/pregunta1")
	public String busqueda(Locale locale, Model model, HttpSession session) {

		QuestionModel t = questionServiceService.eleccion1();
		session.setAttribute("trial", t);

		model.addAttribute("control", "t");
		model.addAttribute("t", t);
		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("us", a.getUsername());
		List<String> preguntas = new ArrayList<>();
		preguntas.add(t.getRespuesta1());
		preguntas.add(t.getRespuesta2());

		preguntas.add(t.getRespuesta3());

		preguntas.add(t.getRespuesta4());

		Collections.shuffle(preguntas);
		model.addAttribute("preguntas", preguntas);
		return "trials";
	}

	@PostMapping(value = "/pregunta1")
	public String pregunta11(@RequestParam("pregunta") String pregunta, Locale locale, Model model,
			HttpSession session) {
		model.addAttribute("control", "a");
		TrialModel trial = new TrialModel();

		TrialQuestionModel g = new TrialQuestionModel();
		g.setAnswer(pregunta);

		trial.setCreatedDate(LocalDate.now());
		trial.setType("1");
		QuestionModel t = (QuestionModel) session.getAttribute("trial");
		UserModel a = (UserModel) session.getAttribute("id");
		trial.setUserId(Long.valueOf(a.getId()));
		for (String i : t.getBuena()) {
			if (pregunta.equals(i)) {
				model.addAttribute("control", "a");
				model.addAttribute("a", "Buena");
				trial.setResults(1);

				break;

			}
		}
		if (!model.containsAttribute("a")) {
			model.addAttribute("control", "b");
			model.addAttribute("b", "Respuesta errónea");
			trial.setResults(0);

		}
		trialService.save(trial);

		model.addAttribute("us", a.getUsername());
		g.setTrial(trial.getId());
		g.setQuestion(t.getId());
		trialQuestionService.save(g);
		a.setLastScore(trial.getResults() + "/" + 1);
		a.setTotalTrials(a.getTotalTrials() + 1);
		userService.save(a);
		session.removeAttribute("trial");
		return "trials";
	}

	@GetMapping(value = "/pregunta5")
	public String busqueda5(@RequestParam(name = "extra", required = false) String extra, Locale locale, Model model,
			HttpSession session) {
		List<QuestionModel> t = new ArrayList<>();
		if (extra != null) {
			List<ViewModel> r = viewService.findAllByTheme(extra);
			List<Integer> inte = r.stream().map(rC -> rC.getId()).distinct().collect(Collectors.toList());

			t = questionServiceService.eleccion5Theme(inte);
		} else {
			t = questionServiceService.eleccion5();
		}
		List<TrialQuestionModel> quest = new ArrayList<>();
		session.setAttribute("quest", quest);

		session.setAttribute("trials", t);
		session.setAttribute("trial", t.get(0));

		List<Boolean> l = new ArrayList<>();
		session.setAttribute("resp", l);
		model.addAttribute("trial", t.get(0));

		model.addAttribute("control", "t5");

		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("us", a.getUsername());

		List<String> preguntas = new ArrayList<>();
		preguntas.add(t.get(0).getRespuesta1());
		preguntas.add(t.get(0).getRespuesta2());
		preguntas.add(t.get(0).getRespuesta3());
		preguntas.add(t.get(0).getRespuesta4());

		Collections.shuffle(preguntas);
		model.addAttribute("preguntas", preguntas);

		return "trials";
	}

	@PostMapping(value = "/pregunta5")
	public String pregunta51(@RequestParam("pregunta") String pregunta, Locale locale, Model model,
			HttpSession session) {
		TrialModel trial = new TrialModel();

		trial.setCreatedDate(LocalDate.now());
		trial.setType("5");
		UserModel a = (UserModel) session.getAttribute("id");
		a = userService.findById(a.getId());
		QuestionModel t = (QuestionModel) session.getAttribute("trial");
		List<Boolean> l = (List<Boolean>) session.getAttribute("resp");
		List<TrialQuestionModel> quest = (List<TrialQuestionModel>) session.getAttribute("quest");
		if (quest == null) {
			quest = new ArrayList<>();
		}
		TrialQuestionModel tqm = new TrialQuestionModel();
		tqm.setAnswer(pregunta);
		tqm.setQuestion(t.getId());

		quest.add(tqm);
		session.setAttribute("quest", quest);
		List<QuestionModel> trials = (List<QuestionModel>) session.getAttribute("trials");

		for (Integer in = 0; in < t.getBuena().size(); in++) {
			String i = t.getBuena().get(in);

			if (pregunta.equals(i)) {

				l.add(true);
				session.setAttribute("resp", l);

				break;

			} else {
				l.add(false);
				session.setAttribute("resp", l);

				break;
			}
		}

		if (l.size() < trials.size()) {
			model.addAttribute("control", "t5");
			model.addAttribute("trial", trials.get(l.size()));
			List<String> preguntas = new ArrayList<>();
			session.setAttribute("trial", trials.get(l.size()));

			preguntas.add(trials.get(l.size()).getRespuesta1());
			preguntas.add(trials.get(l.size()).getRespuesta2());

			preguntas.add(trials.get(l.size()).getRespuesta3());

			preguntas.add(trials.get(l.size()).getRespuesta4());

			Collections.shuffle(preguntas);
			model.addAttribute("preguntas", preguntas);
		} else {
			model.addAttribute("control", "a");

			String temp = String.valueOf(l.stream().filter(ñ -> ñ == true).count());
			temp = temp + "/5";
			long correctas = l.stream().filter(ñ -> ñ == true).count();
			trial.setResults((int) correctas);
			trial.setUserId((long) a.getId());
			trialService.save(trial);

			model.addAttribute("us", a.getUsername());
			for (TrialQuestionModel garen : quest) {
				garen.setTrial(trial.getId());
				trialQuestionService.save(garen);

			}

			a.setLastScore(trial.getResults() + "/" + 5);
			a.setTotalTrials(a.getTotalTrials() + 1);
			userService.save(a);
			model.addAttribute("a", temp);
		}
		model.asMap().remove("us");
		model.addAttribute("us", a.getUsername());

		return "trials";
	}

	@GetMapping(value = "/pregunta5H")
	public String busqueda5H(Locale locale, Model model, HttpSession session) {
		List<QuestionModel> t = questionServiceService.eleccion5();
		List<TrialQuestionModel> quest = new ArrayList<>();
		session.setAttribute("quest", quest);

		session.setAttribute("trials", t);
		session.setAttribute("trial", t.get(0));

		List<Boolean> l = new ArrayList<>();
		session.setAttribute("resp", l);
		model.addAttribute("trial", t.get(0));
		session.setAttribute("control", "t5H");

		model.addAttribute("control", "t5H");
		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("us", a.getUsername());

		List<String> preguntas = new ArrayList<>();
		preguntas.add(t.get(0).getRespuesta1());
		preguntas.add(t.get(0).getRespuesta2());

		preguntas.add(t.get(0).getRespuesta3());

		preguntas.add(t.get(0).getRespuesta4());

		Collections.shuffle(preguntas);
		model.addAttribute("preguntas", preguntas);
		return "trials";
	}

	@PostMapping(value = "/pregunta5H")
	public String pregunta51H(@RequestParam("pregunta") String pregunta, Locale locale, Model model,
			HttpSession session) {
		QuestionModel t = (QuestionModel) session.getAttribute("trial");
		TrialModel trial = new TrialModel();

		trial.setCreatedDate(LocalDate.now());
		trial.setType("5");
		UserModel a = (UserModel) session.getAttribute("id");
		trial.setUserId(Long.valueOf(a.getId()));
		List<Boolean> l = (List<Boolean>) session.getAttribute("resp");
		List<TrialQuestionModel> quest = (List<TrialQuestionModel>) session.getAttribute("quest");
		if (quest == null) {
			quest = new ArrayList<>();
		}
		TrialQuestionModel tqm = new TrialQuestionModel();
		tqm.setAnswer(pregunta);
		tqm.setQuestion(t.getId());

		quest.add(tqm);
		session.setAttribute("quest", quest);
		List<QuestionModel> trials = (List<QuestionModel>) session.getAttribute("trials");

		if (pregunta == null) {
			l.add(false);
		} else {
			for (Integer in = 0; in < t.getBuena().size(); in++) {
				String i = t.getBuena().get(in);

				if (pregunta.equals(i)) {

					l.add(true);
					session.setAttribute("resp", l);

					break;

				} else {
					l.add(false);
					session.setAttribute("resp", l);

					break;
				}
			}
		}

		if (l.size() < trials.size()) {
			model.addAttribute("control", "t5H");
			model.addAttribute("trial", trials.get(l.size()));
			List<String> preguntas = new ArrayList<>();
			session.setAttribute("trial", trials.get(l.size()));

			preguntas.add(trials.get(l.size()).getRespuesta1());
			preguntas.add(trials.get(l.size()).getRespuesta2());

			preguntas.add(trials.get(l.size()).getRespuesta3());

			preguntas.add(trials.get(l.size()).getRespuesta4());

			Collections.shuffle(preguntas);
			model.addAttribute("preguntas", preguntas);
		} else {
			model.addAttribute("control", "a");
			String temp = String.valueOf(l.stream().filter(ñ -> ñ == true).count());
			temp = temp + "/5";
			long correctas = l.stream().filter(ñ -> ñ == true).count();
			trial.setResults((int) correctas);
			trialService.save(trial);

			model.addAttribute("us", a.getUsername());
			for (TrialQuestionModel garen : quest) {
				garen.setTrial(trial.getId());
				trialQuestionService.save(garen);

			}

			a.setLastScore(trial.getResults() + "/" + 5);
			a.setTotalTrials(a.getTotalTrials() + 1);
			userService.save(a);
			model.addAttribute("a", temp);
			temp = temp + "/5";
			model.addAttribute("a", temp);
		}
		model.asMap().remove("us");
		model.addAttribute("us", a.getUsername());

		return "trials";
	}

	@PostMapping(value = "/timeout")
	public String handleTimeout(Locale locale, Model model, HttpSession session) {
		QuestionModel t = (QuestionModel) session.getAttribute("trial");
		TrialModel trial = new TrialModel();

		trial.setCreatedDate(LocalDate.now());
		trial.setType("5");
		UserModel a = (UserModel) session.getAttribute("id");
		trial.setUserId(Long.valueOf(a.getId()));
		List<Boolean> l = (List<Boolean>) session.getAttribute("resp");
		List<TrialQuestionModel> quest = (List<TrialQuestionModel>) session.getAttribute("quest");
		if (quest == null) {
			quest = new ArrayList<>();
		}
		TrialQuestionModel tqm = new TrialQuestionModel();
		tqm.setAnswer(null);
		tqm.setQuestion(t.getId());

		quest.add(tqm);
		session.setAttribute("quest", quest);
		List<QuestionModel> trials = (List<QuestionModel>) session.getAttribute("trials");
		l.add(false);
		session.setAttribute("resp", l);

		if (l.size() < trials.size()) {
			model.addAttribute("control", "t5H");
			model.addAttribute("trial", trials.get(l.size()));
			List<String> preguntas = new ArrayList<>();
			session.setAttribute("trial", trials.get(l.size()));

			preguntas.add(trials.get(l.size()).getRespuesta1());
			preguntas.add(trials.get(l.size()).getRespuesta2());
			preguntas.add(trials.get(l.size()).getRespuesta3());
			preguntas.add(trials.get(l.size()).getRespuesta4());

			Collections.shuffle(preguntas);
			model.addAttribute("preguntas", preguntas);
		} else {
			model.addAttribute("control", "a");
			String temp = String.valueOf(l.stream().filter(ñ -> ñ == true).count());
			temp = temp + "/5";
			long correctas = l.stream().filter(ñ -> ñ == true).count();
			trial.setResults((int) correctas);
			trialService.save(trial);

			model.addAttribute("us", a.getUsername());
			for (TrialQuestionModel garen : quest) {
				garen.setTrial(trial.getId());
				trialQuestionService.save(garen);

			}

			a.setLastScore(trial.getResults() + "/" + 5);
			a.setTotalTrials(a.getTotalTrials() + 1);
			userService.save(a);
			model.addAttribute("a", temp);
			temp = temp + "/5";
			model.addAttribute("a", temp);
		}
		model.addAttribute("us", a.getUsername());
		model.asMap().remove("quest");
		return "trials";
	}

	@GetMapping(value = "/trials-done")
	public String busquedaTrials(Locale locale, Model model, HttpSession session) {
		UserModel a = (UserModel) session.getAttribute("id");
		List<TrialModel> trials = trialService.getAllFromUser(Long.valueOf(a.getId()));

		// Ordenar por fecha
		trials.sort(Comparator.comparing(TrialModel::getCreatedDate));

		// Extraer fechas (como string) y resultados
		List<String> fechas = new ArrayList<>();
		List<Double> resultados = new ArrayList<>();

		for (TrialModel t : trials) {
			fechas.add(t.getCreatedDate().toString());
			resultados.add(Double.valueOf(t.getResults()));
		}

		model.addAttribute("lista", trials); // para la lista HTML
		model.addAttribute("labels", fechas); // eje X
		model.addAttribute("data", resultados); // eje Y
		model.addAttribute("labels", fechas); // eje X

		Map<String, Double> promedioPorTipo = new HashMap<>();

		Map<String, List<TrialModel>> porTipo = trials.stream().collect(Collectors.groupingBy(TrialModel::getType));

		for (Map.Entry<String, List<TrialModel>> entry : porTipo.entrySet()) {
			double promedio = entry.getValue().stream().mapToDouble(t -> Double.parseDouble(t.getResults().toString()))
					.average().orElse(0.0);
			promedioPorTipo.put(entry.getKey().toString(), promedio);
		}

		model.addAttribute("promedioPorTipo", promedioPorTipo);

		Map<String, Long> histogram = new LinkedHashMap<>();
		Integer[] bins = { 0, 1, 2, 3, 4, 5, 6 };

		for (int i = 0; i < bins.length-1; i++) {
			String label = bins[i].toString();
			histogram.put(label, 0L);
		}

		for (TrialModel t : trials) {
			double r = Double.valueOf(t.getResults());
			for (int i = 0; i < bins.length - 1; i++) {
				if (r >= bins[i] && r < bins[i + 1]) {
					String label = bins[i].toString();
					histogram.put(label, histogram.get(label) + 1);
					break;
				}
			}
		}

		model.addAttribute("histogramLabels", histogram.keySet());
		model.addAttribute("histogramValues", histogram.values());
	    model.addAttribute("idUser", a.getId()); // eje X

		return "trialsDone";
	}
	
	@GetMapping(value = "/trials-done-admin")
	public String busquedaTrials2(Locale locale, Model model, HttpSession session) {
	    UserModel a = (UserModel) session.getAttribute("id");
	    List<TrialModel> trials = trialService.findAll();

	    trials.sort(Comparator.comparing(TrialModel::getCreatedDate));

	    List<String> fechas = new ArrayList<>();
	    List<Double> resultados = new ArrayList<>();

	    for (TrialModel t : trials) {
	        fechas.add(t.getCreatedDate().toString());
	        resultados.add(Double.valueOf(t.getResults()));
	    }

	    model.addAttribute("lista", trials); 
	    model.addAttribute("labels", fechas); 
	    model.addAttribute("data", resultados); 
	    Map<String, Double> promedioPorTipo = new HashMap<>();
	    Map<String, List<TrialModel>> porTipo = trials.stream()
	            .collect(Collectors.groupingBy(TrialModel::getType));

	    for (Map.Entry<String, List<TrialModel>> entry : porTipo.entrySet()) {
	        double promedio = entry.getValue().stream()
	                .mapToDouble(t -> Double.parseDouble(t.getResults().toString()))
	                .average().orElse(0.0);
	        promedioPorTipo.put(entry.getKey(), promedio);
	    }

	    model.addAttribute("promedioPorTipo", promedioPorTipo);
	    List<TrialQuestionModel> userTrialQuestions = trialQuestionService.findAll();


	 Map<String, List<Double>> resultadosPorTema = new HashMap<>();

	 for (TrialQuestionModel tq : userTrialQuestions) {
	     QuestionModel question = questionServiceService.findById(tq.getQuestion());
	     ViewModel view = viewService.findById(question.getViewId());

	     if (view != null && view.getTheme() != null) {
	         String tema = view.getTheme();
	         TrialModel lol =  trialService.findById(tq.getTrial());
	         double resultado = lol.getResults();
	         resultadosPorTema.computeIfAbsent(tema, k -> new ArrayList<>()).add(resultado);
	     }
	 }

	 Map<String, Double> promedioPorTema = new TreeMap<>();
	 for (Map.Entry<String, List<Double>> entry : resultadosPorTema.entrySet()) {
	     double promedio = entry.getValue().stream()
	         .mapToDouble(Double::doubleValue)
	         .average()
	         .orElse(0.0);
	     promedioPorTema.put(entry.getKey(), promedio);
	 }

	 model.addAttribute("mediaPorTema", promedioPorTema);

	    Map<String, Long> histogram = new LinkedHashMap<>();
	    Integer[] bins = { 0, 1, 2, 3, 4, 5 };

	    for (int i = 0; i < bins.length - 1; i++) {
	        String label = bins[i].toString();
	        histogram.put(label, 0L);
	    }

	    for (TrialModel t : trials) {
	        double r = Double.valueOf(t.getResults());
	        for (int i = 0; i < bins.length - 1; i++) {
	            if (r >= bins[i] && r < bins[i + 1]) {
	                String label = bins[i].toString();
	                histogram.put(label, histogram.get(label) + 1);
	                break;
	            }
	        }
	    }

	    model.addAttribute("histogramLabels", histogram.keySet());
	    model.addAttribute("histogramValues", histogram.values());

	    return "trialsDone";
	}
	
	


	@GetMapping("/cuestionario/{id}")
	public String verCuestionario(@PathVariable Integer id, Model model, HttpSession session) {
		TrialModel cuestionario = trialService.findById(id);
		if (cuestionario == null) {
			return "error";
		}

		List<TrialQuestionModel> resp = trialQuestionService.getAllFromTrial(id);
		List<QuestionModel> quest = new ArrayList<>();

		for (TrialQuestionModel v : resp) {
			QuestionModel question = questionServiceService.findById(v.getQuestion());
			if (question != null) {
				quest.add(question);
			} else {
				System.out.println("Pregunta no encontrada para ID: " + v.getQuestion());
			}
		}

		model.addAttribute("cuestionario", cuestionario);
		model.addAttribute("preguntas", quest);
		model.addAttribute("respuestas", resp);

		return "detalleCuestionario";
	}

	@GetMapping("/pregunta/{id}")
	public String verPregunta(@PathVariable int id, Model model) {
		ViewModel vm = viewService.findById(id);
		
		String url = UriComponentsBuilder.fromPath("/ver-vista")
			    .queryParam("theme", vm.getTheme())
			    .queryParam("page", vm.getSheet())
			    .build()
			    .encode() // importante
			    .toUriString()
			    .replace("%20", "+"); 

			return "redirect:" + url;

	}

	@GetMapping(value = "/editarPreguntas")
	public String editarVistas(Locale locale, Model model, HttpSession session) {
		List<QuestionModel> rey = questionServiceService.findAll();
		model.addAttribute("control", "control");
		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("usuario", a.getUsername());
		model.addAttribute("questions", rey);

		return "editarPregunta";
	}

	@GetMapping(value = "/questionEditAdmin/{id}")
	public String userEditAdmin(@PathVariable Integer id, Locale locale, Model model, HttpSession session) {
		UserModel u = (UserModel) session.getAttribute("id");

		QuestionModel user = questionServiceService.findById(id);
		model.addAttribute("question", user.getPregunta());
		model.addAttribute("answer1", user.getRespuesta1());
		model.addAttribute("answer2", user.getRespuesta2());
		model.addAttribute("answer3", user.getRespuesta3());
		model.addAttribute("answer4", user.getRespuesta4());

		List<ThemeModel> themes = themeService.findAll(); 
		model.addAttribute("themes", themes);

		List<ViewModel> view = viewService.findAll();
		model.addAttribute("view", view);

		List<String> correctas = user.getBuena();
		String primeraCorrecta = (correctas != null && !correctas.isEmpty()) ? correctas.get(0) : "";
		model.addAttribute("correct", primeraCorrecta);

		model.addAttribute("viewId", user.getViewId());

		model.addAttribute("idQuestion", id);

		model.addAttribute("id", u.getId());

		return "editQuestion";
	}

	@GetMapping(value = "/questionEditAdminNew")
	public String ViewEditAdmin(Locale locale, Model model, HttpSession session) {
		UserModel u = (UserModel) session.getAttribute("id");

		List<ThemeModel> themes = themeService.findAll();
		model.addAttribute("themes", themes);

		List<ViewModel> view = viewService.findAll(); 
		model.addAttribute("view", view);
		model.addAttribute("id", u.getId());
		model.addAttribute("idQuestion", 0);

		// session.setAttribute("id", u);

		return "editQuestion";
	}

	@PostMapping(value = "/questionEdit")
	public String processEditForm(@RequestParam("question") String pregunta, @RequestParam("answer1") String respuesta1,
			@RequestParam("answer2") String respuesta2, @RequestParam("answer3") String respuesta3,
			@RequestParam("answer4") String respuesta4, @RequestParam("correct") String correcta,
			@RequestParam("viewId") int viewId,

			Model model, HttpSession session) {
		UserModel u = (UserModel) session.getAttribute("id");

		QuestionModel user = new QuestionModel();
		user.setPregunta(pregunta);
		user.setRespuesta1(respuesta1);
		user.setRespuesta2(respuesta2);
		user.setRespuesta3(respuesta3);
		user.setRespuesta4(respuesta4);

		List<String> listaBuena = new ArrayList<>();
		listaBuena.add(correcta);
		user.setBuena(listaBuena);

		user.setViewId(viewId);
		questionServiceService.save(user); 
		model.addAttribute("id", u.getId());
		if (u.getIsAdmin() == true) {
			model.addAttribute("admin", "TRUE");
		}

		return "redirect:/userFind";
	}

	@PostMapping(value = "/questionEditAdmin/questionEdit")
	public String viewEdit(@RequestParam("question") String pregunta, @RequestParam("answer1") String respuesta1,
			@RequestParam("answer2") String respuesta2, @RequestParam("answer3") String respuesta3,
			@RequestParam("answer4") String respuesta4, @RequestParam("correct") String correcta,
			@RequestParam("viewId") int viewId, @RequestParam("idQuestion") int questionId,

			Model model, HttpSession session) {
		UserModel u = (UserModel) session.getAttribute("id");
		QuestionModel user = questionServiceService.findById(questionId);
		user.setPregunta(pregunta);
		user.setRespuesta1(respuesta1);
		user.setRespuesta2(respuesta2);
		user.setRespuesta3(respuesta3);
		user.setRespuesta4(respuesta4);

		List<String> listaBuena = new ArrayList<>();
		listaBuena.add(correcta);
		user.setBuena(listaBuena);

		user.setViewId(viewId);
		questionServiceService.save(user); 
		model.addAttribute("id", u.getId());
		if (u.getIsAdmin() == true) {
			model.addAttribute("admin", "TRUE");
		}

		return "redirect:/userFind";

	}

	@PostMapping("/deleteQuestion/{id}")
	public String deleteQuestion(@PathVariable Integer id, Model model) {
		try {
			questionServiceService.deleteById(id);
		} catch (Exception e) {
		}
		return "redirect:/editarPreguntas"; 
	}

}
