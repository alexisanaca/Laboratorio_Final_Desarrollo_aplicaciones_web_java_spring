package pe.edu.tecsup.tienda.demo.services;

import java.util.List;
import pe.edu.tecsup.tienda.demo.entities.Categoria;

public interface CategoriaService {
    List<Categoria> findAll() throws Exception;
}