package pe.edu.tecsup.tienda.demo.services;

import java.util.List;
import org.springframework.stereotype.Service;
import pe.edu.tecsup.tienda.demo.entities.Categoria;
import pe.edu.tecsup.tienda.demo.Repositories.CategoriaRepository;

@Service
public class CategoriaServiceImpl implements CategoriaService {
    //Inyeccion de JPA por medio del repositorio ()
    private final CategoriaRepository categoriaRepository;

    //Contructor nose para que sirve ademas no dice que spring ya te evita esto??
    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }
    //Aca unimos el contrato de service al metodo de JPA
    @Override
    public List<Categoria> findAll() throws Exception {
        return categoriaRepository.findAll();
    }
}