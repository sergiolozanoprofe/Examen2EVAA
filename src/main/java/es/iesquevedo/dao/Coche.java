package es.iesquevedo.dao;

import es.iesquevedo.modelo.Coche;
import java.util.List;
import java.util.Optional;
import es.iesquevedo.dao.CocheRepository;
public interface Coche {
    boolean create(Coche coche);
    boolean deleteById(String id);
    List<Coche> findAll();
    Optional<Coche> findById(String id);
    void update(Coche coche);
}