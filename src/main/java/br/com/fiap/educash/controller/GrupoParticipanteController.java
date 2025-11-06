package br.com.fiap.educash.controller;

import br.com.fiap.educash.model.GrupoParticipante;
import br.com.fiap.educash.model.GrupoParticipanteId;
import br.com.fiap.educash.service.GrupoParticipanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grupos-participantes")
public class GrupoParticipanteController {

    @Autowired
    private GrupoParticipanteService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GrupoParticipante salvar(@RequestBody GrupoParticipante grupoParticipante) {
        return service.criar(grupoParticipante);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<GrupoParticipante> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{idGrupo}/{idUsuario}")
    @ResponseStatus(HttpStatus.OK)
    public GrupoParticipante buscarPorId(@PathVariable Long idGrupo, @PathVariable Long idUsuario) {
        GrupoParticipanteId id = new GrupoParticipanteId(idGrupo, idUsuario);
        return service.buscarPorId(idGrupo, idUsuario);
    }

    @PutMapping("/{idGrupo}/{idUsuario}")
    @ResponseStatus(HttpStatus.OK)
    public GrupoParticipante atualizar(
            @PathVariable Long idGrupo,
            @PathVariable Long idUsuario,
            @RequestBody GrupoParticipante grupoParticipante) {

        GrupoParticipanteId id = new GrupoParticipanteId(idGrupo, idUsuario);
        return service.atualizar(id, grupoParticipante);
    }

    @DeleteMapping("/{idGrupo}/{idUsuario}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long idGrupo, @PathVariable Long idUsuario) {
        GrupoParticipanteId id = new GrupoParticipanteId(idGrupo, idUsuario);
        service.deletar(id);
    }
}
