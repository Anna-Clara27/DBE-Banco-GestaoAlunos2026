package br.com.anna.gestaoalunos2026.services;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.anna.gestaoalunos2026.exceptions.ResourceNotFoundException;
import br.com.anna.gestaoalunos2026.model.Aluno;
import br.com.anna.gestaoalunos2026.repositories.AlunoRepository;



@Service
public class AlunoService {
 
    private final Logger logger = Logger.getLogger(AlunoService.class.getName());
    
    @Autowired 
    private AlunoRepository repository;

 public Aluno buscarPorId(Long id){ 
    logger.info("Buscando aluno por ID!!!");
    return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Nao ha registros para esse ID")); 
}
 public List<Aluno> buscarTodas(){ 
    logger.info("Buscando lista de alunos!!!");
    return repository.findAll(); 
}
 public Aluno criar(Aluno a){ 
   logger.info("Criando um novo aluno!!!");
    return repository.save(a);
}
 public Aluno atualizar(Aluno a){ 
    logger.info("Atualizando aluno!!!");
    var entity = buscarPorId(a.getId()); entity.setNome(a.getNome()); entity.setSobrenome(a.getSobrenome()); entity.setEndereco(a.getEndereco()); entity.setCpf(a.getCpf()); entity.setNumeroMatricula(a.getNumeroMatricula()); entity.setCurso(a.getCurso()); entity.setPeriodo(a.getPeriodo()); 
    return repository.save(entity);
}
 public void deletar(Long id){
    logger.info("Deletando aluno!!!");
    repository.delete(buscarPorId(id));
 }
}