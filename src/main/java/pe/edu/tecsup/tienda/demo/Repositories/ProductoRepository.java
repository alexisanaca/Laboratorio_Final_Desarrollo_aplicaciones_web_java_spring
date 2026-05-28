package pe.edu.tecsup.tienda.demo.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.tecsup.tienda.demo.entities.Producto;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // La query exacta que pide el ejercicio del laboratorio
    @Query("SELECT p FROM Producto p WHERE p.nombre LIKE %:name%")
    List<Producto> searchByNameLike(@Param("name") String name);
}