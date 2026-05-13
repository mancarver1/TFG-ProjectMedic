package com.ProjecMedic.ProjecMedic.Controller.Vistas;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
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

import com.ProjecMedic.ProjecMedic.Model.Theme.ThemeModel;
import com.ProjecMedic.ProjecMedic.Model.Theme.ThemeService;
import com.ProjecMedic.ProjecMedic.Model.User.UserModel;
import com.ProjecMedic.ProjecMedic.Model.User.UserService;
import com.ProjecMedic.ProjecMedic.Model.View.ViewModel;
import com.ProjecMedic.ProjecMedic.Model.View.ViewService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ViewsResource {
	
	@Autowired
	private ViewService viewService;
	
	@Autowired
	private ThemeService themeService;
	
	@GetMapping(value = "/busqueda")
	public String busqueda(@RequestParam(value = "page", required = false) Integer page, 
	                       @RequestParam(value = "search", required = false) String search, 
	                       Locale locale, Model model, HttpSession session) {

	    model.addAttribute("control", "control");
	    UserModel a = (UserModel) session.getAttribute("id");
	    model.addAttribute("us", a.getUsername());

	    List<ViewModel> l = viewService.findAll();

	    Map<String, List<ViewModel>> temasMap = l.stream()
	        .collect(Collectors.groupingBy(ViewModel::getTheme));

	    if (search != null && !search.isEmpty()) {
	        temasMap = temasMap.entrySet().stream()
	            .filter(entry -> entry.getKey().toLowerCase().contains(search.toLowerCase()) || 
	                             entry.getValue().stream().anyMatch(v -> v.getTittle().toLowerCase().contains(search.toLowerCase())))
	            .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
	    }

	    List<String> temas = new ArrayList<>(temasMap.keySet());
	    int pageSize = 5;
	    int currentPage = (page != null && page > 0) ? page : 1;
	    int startItem = (currentPage - 1) * pageSize;

	    List<String> temasPaginados;
	    if (temas.size() < startItem) {
	        temasPaginados = Collections.emptyList(); 
	    } else {
	        int toIndex = Math.min(startItem + pageSize, temas.size());
	        temasPaginados = temas.subList(startItem, toIndex);
	    }

	    model.addAttribute("temasMap", temasMap);
	    model.addAttribute("temasPaginados", temasPaginados);
	    model.addAttribute("currentPage", currentPage);
	    model.addAttribute("totalPages", (int) Math.ceil((double) temas.size() / pageSize));
	    model.addAttribute("searchQuery", search);

	    return "busqueda";
	}



	@GetMapping("/ver-vista")
	public String verVista(
	    @RequestParam String theme,
	    @RequestParam(defaultValue = "0") int page,
	    Model model, HttpSession session
	) {
	    List<ViewModel> all = viewService.findAllByTheme(theme);

	    List<ViewModel> sorted = all.stream()
	        .sorted(Comparator.comparingInt(ViewModel::getSheet).reversed())
	        .collect(Collectors.toList());
	    UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("us", a.getUsername());
	    int pageSize = 1;
	    int totalPages = (int) Math.ceil((double) sorted.size() / pageSize);
	    int currentPage = Math.max(0, Math.min(page, totalPages - 1));

	    int start = currentPage * pageSize;
	    int end = Math.min(start + pageSize, sorted.size());
	    List<ViewModel> pageContent = sorted.subList(start, end);

	    model.addAttribute("view", pageContent.get(0));
	    model.addAttribute("theme", theme);
	    model.addAttribute("page", currentPage);
	    model.addAttribute("totalPages", totalPages);
	    model.addAttribute("control", theme + currentPage);

	    return "vista-theme";
	}



	@GetMapping(value = "/home")
	public String volver1(Locale locale, Model model, HttpSession session) {
		// model.addAttribute("control", "control");
		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("usuario", a.getUsername());
		if(a.getIsAdmin()==true) {
			model.addAttribute("admin", "TRUE");
			
		}
		return "home";
	}

	@GetMapping(value = "/salir")
	public String salir(Locale locale, Model model, HttpSession session) {
		// model.addAttribute("control", "control");
		return "login";
	}

	@GetMapping(value = "/evaluacion")
	public String evaluacion(Locale locale, Model model, HttpSession session) {
		model.addAttribute("control", "control");
		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("us", a.getUsername());
		return "trials";
	}
	@GetMapping(value = "/adminVista")
	public String adminVista(Locale locale, Model model, HttpSession session) {
		model.addAttribute("control", "control");
		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("usuario", a.getUsername());
		return "homeAdmin";
	}

	@GetMapping(value = "/sistematica-exploracion")
	public String exploracion(Locale locale, Model model, HttpSession session) {
	    model.addAttribute("control", "sistematica-exploracion");
	    UserModel a = (UserModel) session.getAttribute("id");
	    model.addAttribute("us", a.getUsername());
	    return "busqueda";
	}


	@GetMapping(value = "/sistemetica-exploracion1")
	public String exploracio1n(Locale locale, Model model, HttpSession session) {
		model.addAttribute("control", "sistemetica-exploracion1");
		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("us", a.getUsername());
		return "busqueda";
	}

	@GetMapping(value = "/sistemetica-exploracion2")
	public String exploracion2(Locale locale, Model model, HttpSession session) {
		model.addAttribute("control", "sistemetica-exploracion2");
		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("us", a.getUsername());
		return "busqueda";
	}

	@GetMapping(value = "/sistemetica-exploracion3")
	public String exploracion3(Locale locale, Model model, HttpSession session) {
		model.addAttribute("control", "sistemetica-exploracion3");
		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("us", a.getUsername());
		return "busqueda";
	}

	@GetMapping(value = "/principales-artefactos")
	public String principalesArtefactos(Locale locale, Model model, HttpSession session) {
		model.addAttribute("control", "principales-artefactos");
		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("us", a.getUsername());
		return "busqueda";
	}

	@GetMapping(value = "/principales-artefactos1")
	public String principalesArtefactos1(Locale locale, Model model, HttpSession session) {
		model.addAttribute("control", "principales-artefactos1");
		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("us", a.getUsername());
		return "busqueda";
	}

	@GetMapping(value = "/patrones-pulmonares")
	public String patronesPulmonares(Locale locale, Model model, HttpSession session) {

		return "busqueda";
	}

	@GetMapping(value = "/causas-distres-respiratorio")
	public String causasDistresResp(Locale locale, Model model, HttpSession session) {

		return "busqueda";
	}
	
	@GetMapping(value = "/editarVistas")
	public String editarVistas(Locale locale, Model model, HttpSession session) {
		List<ViewModel>rey = viewService.findAll();
		model.addAttribute("control", "control");
		 List<ViewModel> allViews = viewService.findAll();
		    Map<String, List<ViewModel>> viewsByTheme = allViews.stream()
		        .collect(Collectors.groupingBy(ViewModel::getTheme)); // agrupa por tema

		    model.addAttribute("viewsByTheme", viewsByTheme);
		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("usuario", a.getUsername());
		model.addAttribute("views", rey);

		return "editarVista";
	}
	
	@GetMapping(value = "/editarTemas")
	public String editarTemas(Locale locale, Model model, HttpSession session) {
		List<ThemeModel>rey = themeService.findAll();
		model.addAttribute("control", "control");
		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("usuario", a.getUsername());
		model.addAttribute("themes", rey);

		return "editarTema";
	}
	
	@GetMapping(value = "/viewEditAdmin/{id}")
	public String userEditAdmin(@PathVariable Integer id,Locale locale, Model model, HttpSession session) {
		UserModel u = (UserModel) session.getAttribute("id");
		ViewModel user = viewService.findById(id);
		model.addAttribute("tittle", user.getTittle());
		model.addAttribute("sheet", user.getSheet());
		model.addAttribute("content", user.getContent());
	    model.addAttribute("imagePath", user.getImagePath()); 
	    model.addAttribute("imagePath2", user.getImagePath2()); 

	    model.addAttribute("idView", id);
	    List<ThemeModel> themes = themeService.findAll(); 
	    model.addAttribute("themes", themes);
		model.addAttribute("id", u.getId());
		// session.setAttribute("id", u);

		return "editView";
	}
	@GetMapping(value = "/viewEditAdminNew")
	public String ViewEditAdmin(Locale locale, Model model, HttpSession session) {
		UserModel u = (UserModel) session.getAttribute("id");
		
	    List<ThemeModel> themes = themeService.findAll(); 
	    model.addAttribute("themes", themes);
		model.addAttribute("id", u.getId());
		model.addAttribute("idView", 0);

		// session.setAttribute("id", u);

		return "editView";
	}
	

	@PostMapping(value = "/viewEdit")
	public String ViewEditAdmin2(@ModelAttribute ViewModel v, Locale locale, Model model, HttpSession session) {
	    UserModel u = (UserModel) session.getAttribute("id");
	    ViewModel user = new ViewModel();

	    model.addAttribute("id", u.getId());
	    user.setContent(v.getContent());
	    user.setSheet(v.getSheet());
	    user.setTheme(v.getTheme());
	    user.setTittle(v.getTittle());

	    if (v.getImageFile() != null && !v.getImageFile().isEmpty()) {
	        try {
	            String uploadDir = "C:/ProjecMedic/uploads/";
	            String fileName = UUID.randomUUID() + "_" + v.getImageFile().getOriginalFilename();
	            Path uploadPath = Paths.get(uploadDir);

	            if (!Files.exists(uploadPath)) {
	                Files.createDirectories(uploadPath);
	            }

	            Path filePath = uploadPath.resolve(fileName);
	            Files.copy(v.getImageFile().getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

	            user.setImagePath("uploads/" + fileName);

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	    if (v.getImageFile2() != null && !v.getImageFile2().isEmpty()) {
	        try {
	        	
	            String uploadDir = "C:/ProjecMedic/uploads/";
	            
	            String fileName2 = UUID.randomUUID() + "_" + v.getImageFile2().getOriginalFilename();
	            Path uploadPath = Paths.get(uploadDir);

	            if (!Files.exists(uploadPath)) {
	                Files.createDirectories(uploadPath);
	            }

	            Path filePath2 = uploadPath.resolve(fileName2);
	            Files.copy(v.getImageFile2().getInputStream(), filePath2, StandardCopyOption.REPLACE_EXISTING);

	            user.setImagePath2("uploads/" + fileName2);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    viewService.save(user);

	    if (u.getIsAdmin()) {
	        model.addAttribute("admin", "TRUE");
	    }

	    return "redirect:/userFind";
	}


	@PostMapping(value = "/viewEditAdmin/viewEdit")
	public String viewEdit(@ModelAttribute ViewModel v, Locale locale, Model model, HttpSession session) {
		UserModel u = (UserModel) session.getAttribute("id");
		ViewModel user = viewService.findById(v.getId());
		user.setContent(v.getContent());
		user.setSheet(v.getSheet());
		user.setTheme(v.getTheme());
		user.setTittle(v.getTittle());
		viewService.save(user);
		model.addAttribute("id", u.getId());
		if(u.getIsAdmin()== true) {
			model.addAttribute("admin", "TRUE");}
		
		return "redirect:/userFind";
	
	}
	
	@PostMapping("/deleteView/{id}")
	public String deleteView(@PathVariable Integer id) {
		viewService.deleteById(id);
	    return "redirect:/editarVistas"; 
	}
	@GetMapping(value = "/themeEditAdmin/{id}")
	public String themeEditAdmin(@PathVariable Integer id, Locale locale, Model model, HttpSession session) {
	    UserModel u = (UserModel) session.getAttribute("id");
	    ThemeModel theme = themeService.findById(id);

	    model.addAttribute("theme", theme.getTheme());
	    
	    model.addAttribute("idTheme", id);
	    model.addAttribute("id", u.getId());

	    return "editTheme";
	}
	@GetMapping(value = "/themeEditAdminNew")
	public String themeEditAdminNew(Locale locale, Model model, HttpSession session) {
	    UserModel u = (UserModel) session.getAttribute("id");

	    model.addAttribute("id", u.getId());
	    model.addAttribute("idTheme", 0); // nuevo

	    return "editTheme";
	}

	@PostMapping(value = "/themeEdit")
	public String themeEdit(@ModelAttribute ThemeModel t, Locale locale, Model model, HttpSession session) {
	    UserModel u = (UserModel) session.getAttribute("id");
	    ThemeModel theme = new ThemeModel();

	    theme.setTheme(t.getTheme());
	    theme.setStatus(false);


	    themeService.save(theme);

	    model.addAttribute("id", u.getId());
	    if (u.getIsAdmin() == true) {
	        model.addAttribute("admin", "TRUE");
	    }

	    return "redirect:/editarTemas";
	}
	@PostMapping(value = "/themeEditAdmin/themeEdit")
	public String themeEditExisting(@ModelAttribute ThemeModel t, Locale locale, Model model, HttpSession session) {
	    UserModel u = (UserModel) session.getAttribute("id");
	    ThemeModel theme = themeService.findById(t.getId());

	    theme.setTheme(t.getTheme());
	   
	    theme.setStatus(false);
	    themeService.save(theme);

	    model.addAttribute("id", u.getId());
	    if (u.getIsAdmin() == true) {
	        model.addAttribute("admin", "TRUE");
	    }

	    return "redirect:/editarTemas";
	}

	@PostMapping("/deleteTheme/{id}")
	public String deleteTheme(@PathVariable Integer id) {
	    themeService.deleteById(id);
	    return "redirect:/editarTemas"; 
	    
	}@PostMapping("/publishTheme/{id}")
	public String publishTheme(@PathVariable Integer id) {
	    ThemeModel t = themeService.findById(id);
	    t.setStatus(!t.getStatus());
	    themeService.save(t);
	    return "redirect:/editarTemas";
	}


}
