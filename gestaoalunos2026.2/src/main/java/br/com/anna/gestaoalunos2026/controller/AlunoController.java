package br.com.anna.gestaoalunos2026.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.anna.gestaoalunos2026.exceptions.RequisicaoInvalidaException;
import br.com.anna.gestaoalunos2026.model.Aluno;
import br.com.anna.gestaoalunos2026.services.AlunoService;
import br.com.anna.gestaoalunos2026.services.ValidaIdService;


@RestController
@RequestMapping("/aluno")
public class AlunoController {

     @Autowired
    private AlunoService service;

    @Autowired
    private ValidaIdService valida;

    @GetMapping("/{id}")
    public Aluno buscarPorId(@PathVariable String id) {

        if (!valida.validaId(id)) {
           throw new RequisicaoInvalidaException("ID nao e valido");
        }

        Long idBD = valida.convertToLong(id);

        return service.buscarPorId(idBD);
    }

    @GetMapping
    public List<Aluno> buscarTodas() {
        return service.buscarTodas();
    }

    @PostMapping(
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE)
    public Aluno criar(@RequestBody Aluno aluno) {
        return service.criar(aluno);
    }

    @PutMapping(
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE)
    public Aluno atualizar(@RequestBody Aluno aluno) {
        return service.atualizar(aluno);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable String id) {

        if (!valida.validaId(id)) {
            throw new RequisicaoInvalidaException("ID nao e valido");
        }

        Long idBD = valida.convertToLong(id);

        service.deletar(idBD);

        return ResponseEntity.noContent().build();
    }
}