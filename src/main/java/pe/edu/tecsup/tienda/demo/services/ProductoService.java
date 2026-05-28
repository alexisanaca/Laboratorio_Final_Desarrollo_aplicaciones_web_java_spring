package pe.edu.tecsup.tienda.demo.services;

import java.util.List;
import pe.edu.tecsup.tienda.demo.entities.Producto;

public interface ProductoService {

    List<Producto> obtenerProducto() throws Exception;

    Producto findById(Long id) throws Exception;

    void save(Producto producto) throws Exception;

    void deleteById(Long id) throws Exception;

    List<Producto> searchByName(String search) throws Exception;



}