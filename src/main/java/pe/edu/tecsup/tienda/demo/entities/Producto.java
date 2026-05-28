package pe.edu.tecsup.tienda.demo.entities;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;

//Lombok ahorro de codigo
@Getter
@Setter

@Entity //Me gustaria un repaso de Entity
@Table(name = "productos")  //Enlazamos la tabla de bases de datos con la clase de java
public class Producto {

    //ATRIBUTOS DE PRODUCTOS
    @Id  //La anotacion define a este atributo como la llave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Explicacion
    private Long id;
    //bases de datos relacionales
    @ManyToOne //muchos a uno >> muchos productos a una categoria
    @JoinColumn(name = "categorias_id") //Explicacion

    private Categoria categoria;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer stock;
    private String imagen_nombre;
    private String imagen_tipo;
    private Long imagen_tamanio;
    private Integer estado;
    @DateTimeFormat(pattern = "yyyy-MM-dd") // No entiendo esto
    private Date creado;

    @Override //LA EXPORTACION
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", imagen_nombre='" + imagen_nombre + '\'' +
                ", imagen_tipo='" + imagen_tipo + '\'' +
                ", imagen_tamanio=" + imagen_tamanio +
                ", estado=" + estado +
                ", creado=" + creado +
                '}';
    }
}