package com.sk.SpringMVC.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Homecontroller {
   
//handler method which will get invoked
//request comes,it will return view name,then from here it sends 
//request to service for processing and maybe data also
   @RequestMapping("/home")
   public String  home() {
	   //
	   return "welcome"; 
   }
}
