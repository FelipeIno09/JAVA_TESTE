package com.spring.tarefa.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ApiController {

   //    Exibe o formulário para o usuário
    @GetMapping("/moeda")
    public ModelAndView moedaForm() {
        return new ModelAndView("moeda.html");
    }

    // Processa a conversão entre euro e real
    @PostMapping("/moeda")
    public ModelAndView moedaResultado(
            @RequestParam (defaultValue = "0") double euro,
            @RequestParam (defaultValue = "0") double real) {

        ModelAndView mv = new ModelAndView("moedaconversao.html");

        double cotacao = 6.21;
        String resultado;

        if (euro > 0  ) {
            double valorEmReal = euro * cotacao;
            resultado = String.format("€ %.2f equivalem a R$ %.2f", euro, valorEmReal);
            mv.addObject("valorEmReal", valorEmReal);
            mv.addObject("moeda", "Euro para Real");
        } else if (real > 0 ) {
            double valorEmEuro = real / cotacao;
            resultado = String.format("R$ %.2f equivalem a € %.2f", real, valorEmEuro);
            mv.addObject("valorEmEuro", valorEmEuro);
            mv.addObject("moeda", "Real para Euro");
        } else {
            resultado = "Por favor, preencha apenas um campo (Euro ou Real)!";
        }

        mv.addObject("resultado", resultado);
        mv.addObject("euro", euro);
        mv.addObject("real", real);

        return mv;
    }

    @GetMapping("/login")
    public ModelAndView loginForm() {
        return new ModelAndView("login.html");
    }
    @PostMapping("/login")
    public ModelAndView loginResultado(
            @RequestParam String usuario,
            @RequestParam String senha) {

        ModelAndView mv = new ModelAndView("loginautentificaçao.html");


        String resultado;

        if (usuario.equals("admin") && senha.equals("123")) {
            resultado = "Login Autorizado";
        }  else {
            resultado = "SENHA ERRADA";
        }

        mv.addObject("resultado", resultado);
        mv.addObject("usuario", usuario);
        mv.addObject("senha", senha);

        return mv;
    }
    @GetMapping("/area")
    public ModelAndView areaForm() {
        return new ModelAndView("area.html");
    }
    @PostMapping("/area")
    public ModelAndView areaResultado(
            @RequestParam double largura,
            @RequestParam double altura) {

        ModelAndView mv = new ModelAndView("arearesultado.html");


        double area = largura * altura;
        String resultado = String.format("A área é %.2f m²", area);


        mv.addObject("resultado", resultado);
        mv.addObject("largura", largura);
        mv.addObject("altura", altura);

        return mv;
    }
    @GetMapping("/tempo")
    public ModelAndView tempoForm() {
        return new ModelAndView("tempo.html");
    }

    @PostMapping("/tempo")
    public ModelAndView tempoResultado(
            @RequestParam (defaultValue = "0") double minuto,
            @RequestParam (defaultValue = "0")double hora) {

        ModelAndView mv = new ModelAndView("tempoconversao.html");
        String resultado;

        if (hora > 0 && minuto == 0) {
            double minutosConvertidos = hora * 60;
            resultado = String.format("%.2f hora(s) equivalem a %.2f minuto(s)", hora, minutosConvertidos);
            mv.addObject("valorConvertido", minutosConvertidos);
            mv.addObject("tipoConversao", "hora para minuto");
        } else if (minuto > 0 && hora == 0) {
            double horasConvertidas = minuto / 60;
            resultado = String.format("%.2f minuto(s) equivalem a %.2f hora(s)", minuto, horasConvertidas);
            mv.addObject("valorConvertido", horasConvertidas);
            mv.addObject("tipoConversao", "minuto para hora");
        } else {
            resultado = "Por favor, preencha apenas um campo (hora ou minuto)!";
        }

        mv.addObject("resultado", resultado);
        mv.addObject("hora", hora);
        mv.addObject("minuto", minuto);

        return mv;
    }
    @GetMapping("/desconto")
    public ModelAndView descontoForm() {
        return new ModelAndView("desconto.html");
    }

    @PostMapping("/desconto")
    public ModelAndView descontoResultado(@RequestParam double preco, double percentual) {
        ModelAndView mv = new ModelAndView("descontoresultado.html");

        double valorDesconto = preco * (percentual / 100);
        double precoFinal = preco - valorDesconto;
        mv.addObject("valorDesconto", valorDesconto);
        mv.addObject("precoFinal", precoFinal);
        return mv;
    }

}
