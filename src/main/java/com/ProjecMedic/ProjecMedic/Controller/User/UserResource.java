package com.ProjecMedic.ProjecMedic.Controller.User;

import java.util.List;
import java.util.Locale;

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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ProjecMedic.ProjecMedic.Configuration.HashUtil;
import com.ProjecMedic.ProjecMedic.Model.User.UserModel;
import com.ProjecMedic.ProjecMedic.Model.User.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserResource {

	@Autowired
	private UserService userService;
	

 


	@GetMapping(value = "/user")
	public String user(Locale locale, Model model, HttpSession session) {

		return "user";
	}

	@GetMapping(value = "/userInfo")
	public String userInfo(Locale locale, Model model, HttpSession session) {
		UserModel g = (UserModel) session.getAttribute("id");
		g = userService.findById(g.getId());
		 String decryptedStoredPassword = HashUtil.decrypt(g.getCont());		

		model.addAttribute("us", g.getUsername());

		model.addAttribute("cont", decryptedStoredPassword);

		model.addAttribute("email", g.getEmail());
		
		model.addAttribute("totalTrials", g.getTotalTrials());
		
		model.addAttribute("last", g.getLastScore());

		return "info";
	}

	@GetMapping(value = "/userFind")
	public String userBack(Locale locale, Model model, HttpSession session) {
		UserModel g = (UserModel) session.getAttribute("id");
		model.addAttribute("usuario", g.getUsername());
		if(g.getIsAdmin()==true) {
			model.addAttribute("admin", "TRUE");
			
		}
		return "home";
	}

	@PostMapping(value = "/userSave")
	public String userSave(@ModelAttribute UserModel u, Locale locale, Model model, HttpSession session) {
		 String decryptedStoredPassword = HashUtil.encrypt(u.getCont());	
		 u.setCont(decryptedStoredPassword);
		 userService.save(u);
		session.setAttribute("id", u);

		model.addAttribute("usuario", u.getUsername());
		model.addAttribute("id", u.getId());
		session.setAttribute("id", u);
		model.addAttribute("us", u.getUsername());
		model.addAttribute("cont",decryptedStoredPassword);
		model.addAttribute("email", u.getEmail());

		model.addAttribute("a", "Hola");

		return "home";
	}

	@PostMapping(value = "/userEdit")
	public String userEdit(@ModelAttribute UserModel u, Locale locale, Model model, HttpSession session) {
		UserModel uk = (UserModel) session.getAttribute("id");
		uk = userService.findById(uk.getId());
		uk.setUsername(u.getUsername());
		 uk.setCont(HashUtil.encrypt(u.getCont()));
		uk.setEmail(u.getEmail());
		userService.save(uk);
		
		model.addAttribute("usuario", u.getUsername());
		session.setAttribute("id", u);
		if(uk.getIsAdmin()== true) {
			model.addAttribute("admin", "TRUE");}
		return "home";
	}
	@PostMapping(value = "/userEditAdmin/userEdit")
	public String userEditAdminuserEdit(@ModelAttribute UserModel u, Locale locale, Model model, HttpSession session) {
		UserModel uk = (UserModel) session.getAttribute("id");

		userService.save(u);
		
		model.addAttribute("usuario", uk.getUsername());
		model.addAttribute("id", uk.getId());
		if(uk.getIsAdmin()== true) {
			model.addAttribute("admin", "TRUE");}
		
		return "redirect:/userFind";
	}
	@GetMapping(value = "/userEdit")
	public String userEdit(Locale locale, Model model, HttpSession session) {
		UserModel u = (UserModel) session.getAttribute("id");
		u = userService.findById(u.getId());
        String decryptedStoredPassword = HashUtil.decrypt(u.getCont());

		model.addAttribute("us", u.getUsername());
		model.addAttribute("cont", decryptedStoredPassword);
		model.addAttribute("email", u.getEmail());
		model.addAttribute("idUser", u.getId());

		model.addAttribute("id", u.getId());
		// session.setAttribute("id", u);

		return "edit";
	}
	
	  @PostMapping("/deleteUser/{id}")
	    public String deleteUser(@PathVariable("id") Integer id) {
	        try {
	            userService.deleteById(id);
	        } catch (Exception e) {
	        }
	        return "redirect:/editarUsuario"; 
	    }
	
	@GetMapping(value = "/userEditAdmin/{id}")
	public String userEditAdmin(@PathVariable Integer id,Locale locale, Model model, HttpSession session) {
		UserModel u = (UserModel) session.getAttribute("id");
		UserModel user = userService.findById(id);
		model.addAttribute("us", user.getUsername());
		model.addAttribute("cont", user.getCont());
		model.addAttribute("email", user.getEmail());
		model.addAttribute("idUser", id);

		model.addAttribute("id", u.getId());
		// session.setAttribute("id", u);

		return "edit";
	}

	@GetMapping(value = "/login")
	public String login(Locale locale, Model model) {
		if (model.getAttribute("a") != null) {
			model.addAttribute("a");
		}
		return "login";
	}

	@PostMapping(value = "/userFind")
	public String userFind(@ModelAttribute UserModel u, Locale locale, Model model, HttpSession session) {

	    List<UserModel> h = userService.findAll();
	    String rt = "login";

	    
	    for (UserModel user : h) {
	        if (user.getCont() != null && user.getUsername() != null) {
	            String storedEncryptedPassword = user.getCont();
	            String storedUsername = user.getUsername();

	            try {
	                String decryptedStoredPassword = HashUtil.decrypt(storedEncryptedPassword);

	                if (storedUsername.equals(u.getUsername()) && decryptedStoredPassword.equals(u.getCont())) {
	                    session.setAttribute("id", user);
	                    model.addAttribute("usuario", user.getUsername());
	                    model.addAttribute("id", user.getId());
	                    model.addAttribute("a", "Hola");

	                    if (Boolean.TRUE.equals(user.getIsAdmin())) {
	                        model.addAttribute("admin", "TRUE");
	                    }

	                    rt = "home";
	                    break;
	                }

	            } catch (Exception e) {
	                model.addAttribute("a", "Error al descifrar contraseña");
	            }
	        }
	    }

	    if (!rt.equals("home")) {
	        model.addAttribute("a", "No se ha encontrado el usuario o la contraseña");
	    }

	    return rt;
	}


	@GetMapping(value = "/editarUsuario")
	public String editarUsuario(Locale locale, Model model, HttpSession session) {
		model.addAttribute("control", "control");
		UserModel a = (UserModel) session.getAttribute("id");
		model.addAttribute("usuario", a.getUsername());
		List<UserModel> users = userService.findAll();
		model.addAttribute("users", users);

		return "editarUsuario";
	}
}
