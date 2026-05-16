package serratec.aula07.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import serratec.aula07.classes.Aluno;
import serratec.aula07.repository.AlunoRepository;

@RestController
@RequestMapping("/alunos")
@Tag(name = "Alunos", description = "Controller responsavel pelos alunos")
public class AlunoController {

    @Autowired
    private AlunoRepository alunoRepository;

    
    @PostMapping
    @Operation(summary = "Cadastrar aluno", description = "Salva um novo aluno")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Aluno cadastrado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Requisição invalida"),
        @ApiResponse(responseCode = "401",description = "Erro de autenticação"),
        @ApiResponse(responseCode = "403", description = "Não há permissão para acessar esse recurso"),
        @ApiResponse(responseCode = "404", description = "Recurso não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do Servidor")
    })
    public Aluno inserir(@RequestBody Aluno aluno) {
        return alunoRepository.save(aluno);
    }


    @GetMapping
    @Operation(summary = "Listar  alunos", description = "Retorna os alunos cadastrados" )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de alunos retornada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Requisição invalida"),
        @ApiResponse(responseCode = "401",description = "Erro de autenticação"),
        @ApiResponse(responseCode = "403", description = "Não há permissão para acessar esse recurso"),
        @ApiResponse(responseCode = "404", description = "Recurso não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do Servidor")
    })
    public List<Aluno> listar() {
        return alunoRepository.findAll();
    }
}