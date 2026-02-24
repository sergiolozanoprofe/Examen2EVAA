package es.iesquevedo.dao;

import java.util.List;
import java.util.Optional;

public interface Alquiler {
    boolean create(Alquiler alquiler);
    boolean deleteById(String id);
    List<es.iesquevedo.modelo.Alquiler> findAll();
    Optional<Alquiler> findById(String id);
}