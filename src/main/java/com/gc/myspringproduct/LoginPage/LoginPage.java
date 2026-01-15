package com.gc.myspringproduct.LoginPage;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes("name")
public class LoginPage {
 
	AuthonticationService auth = new AuthonticationService();

	@RequestMapping(value = "login", method = RequestMethod.GET)
	public String login() {

		return "login";
	}

	@RequestMapping(value = "login", method = RequestMethod.POST)
	public String welcome(@RequestParam String name, @RequestParam String psw, ModelMap modelMap) {
		if(auth.isValidUserAuthonticate(name, psw)) {
			modelMap.put("name", name);
			modelMap.put("psw", psw);
			return "welcome";
		}
		modelMap.put("errorMessage", "Invalid Credentials! Please try again");

		return "login" ;
	}

}
