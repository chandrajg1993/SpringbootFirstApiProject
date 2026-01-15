package com.gc.myspringproduct.home;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class HomeController {


    @RequestMapping(value = "/" ,method = RequestMethod.GET)
    public String home(ModelMap modelMap) {
        modelMap.put("name","Deep Home");
        return "welcome";
    }


    public String getLoggedinUsername() {

        Authentication authentication =SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }
}
