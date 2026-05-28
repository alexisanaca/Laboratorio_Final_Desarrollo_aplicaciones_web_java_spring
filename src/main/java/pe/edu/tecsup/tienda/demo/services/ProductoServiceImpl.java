package pe.edu.tecsup.tienda.demo.services;

import java.util.List;
import org.springframework.stereotype.Service;
import pe.edu.tecsup.tienda.demo.entities.Producto;
import pe.edu.tecsup.tienda.demo.Repositories.ProductoRepository;
@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Producto> obtenerProducto() throws Exception {
        return productoRepository.findAll();
    }

    @Override
    public Producto findById(Long id) throws Exception {
        return productoRepository.findById(id)
                .orElseThrow(() -> new Exception("Producto no encontrado"));
    }

    @Override
    public void save(Producto producto) throws Exception {
        productoRepository.save(producto);
    }

    @Override
    public void deleteById(Long id) throws Exception {
        productoRepository.deleteById(id);
    }

    @Override
    public List<Producto> searchByName(String name) {
        if (name != null && !name.isEmpty()) {
            return productoRepository.searchByNameLike(name);
        }
        return productoRepository.findAll();
    }
}