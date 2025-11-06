package br.com.fiap.educash.service;


import br.com.fiap.educash.model.Usuario;
import br.com.fiap.educash.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;


    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }


    public List<Usuario> listarTodos() {
        return repository.findAll();
    }


    public Usuario buscarPorId(Long id){
        Optional<Usuario> usuario = repository.findById(id);

        if(usuario.isPresent()){
            return usuario.get();
        } else {
            throw new RuntimeException("Usuário não encontrado!");
        }
    }


    public Usuario criar(Usuario usuario) {
        return repository.save(usuario);
    }


    public Usuario atualizar(Long id,Usuario usuario) {
        Optional<Usuario> usuarioAtual = repository.findById(id);
        if (usuarioAtual.isPresent()) {
            return repository.save(usuario);
        } else {
            throw new RuntimeException("Usuário não encontrado!");
        }
    }

    public void deletar(Long id) {
        Optional<Usuario>  usuario = repository.findById(id);
        if (usuario.isPresent()) {
            repository.deleteById(id);
        } else{
            throw new RuntimeException("Usuário não encontrado!");
        }
    }
}