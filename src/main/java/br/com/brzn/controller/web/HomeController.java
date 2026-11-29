package br.com.brzn.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/** Home: painel de transmissões. */
@Controller
public class HomeController {

	@GetMapping("/")
	public String home() {
		return "pages/home";
	}
}
