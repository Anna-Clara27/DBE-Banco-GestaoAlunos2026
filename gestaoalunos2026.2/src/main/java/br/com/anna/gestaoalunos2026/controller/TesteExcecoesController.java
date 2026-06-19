package br.com.anna.gestaoalunos2026.controller;

import br.com.anna.gestaoalunos2026.exceptions.AcessoNaoAutorizadoException;
import br.com.anna.gestaoalunos2026.exceptions.RequisicaoInvalidaException;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/teste")
public class TesteExcecoesController {

    @GetMapping("/int/{v1}")
    public String erroInterno(@PathVariable Integer v1){
        if(v1 == 0) throw new RuntimeException("Erro interno");
        return "OK";
    }

    @GetMapping("/bad/{v1}")
    public String bad(@PathVariable Integer v1){
        if(v1 == 400) throw new RequisicaoInvalidaException("Requisição inválida");
        return "OK";
    }

    @GetMapping("/nao/{v1}")
    public String nao(@PathVariable Integer v1){
        if(v1 == 401) throw new AcessoNaoAutorizadoException("Não autorizado");
        return "OK";
    }
}