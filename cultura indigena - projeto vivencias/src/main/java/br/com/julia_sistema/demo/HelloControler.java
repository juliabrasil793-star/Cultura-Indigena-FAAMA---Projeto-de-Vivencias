package br.com.julia_sistema.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class HelloControler {
    @GetMapping("/atividades")
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    
    public String cardapio(){
        return("forward/atividades.html");
    }
}
