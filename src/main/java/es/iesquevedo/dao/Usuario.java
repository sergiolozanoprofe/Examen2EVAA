package es.iesquevedo.dao;
import es.iesquevedo.dao.UsuarioRepository;

import java.util.List;

public interface Usuario {
    List<Usuario> getAll();
    Usuario getById(int id);
    Usuario save(Usuario Usuario);
}
