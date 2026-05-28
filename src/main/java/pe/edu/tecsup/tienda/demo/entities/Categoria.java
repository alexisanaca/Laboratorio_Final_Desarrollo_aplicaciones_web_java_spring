package pe.edu.tecsup.tienda.demo.entities;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;
//Lombok ahorro de codigo
@Setter
@Getter


@Entity //Declara a Spring que la clase es una entidad persistente JPA
@Table(name = "categorias") //Enlazamos los nombres


public class  Categoria {
    //ATRIBUTOS DE CATEGORIA
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre")
    private String nombre;
    private Integer orden;
    //Bases de datos relacionales >> una categoria contiene muchos productos
    //mappedBy pone sobre el mapa de spring que categoria es la llave foranea
    @OneToMany(mappedBy = "categoria")
    //El atributo productos es declarado como una lista. Muy interesante
    private List<Producto> productos = new ArrayList<>();


    //Y la exportacion
    @Override
    public String toString() {
        return "Categoria{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", orden=" + orden +
                '}';
    }
}