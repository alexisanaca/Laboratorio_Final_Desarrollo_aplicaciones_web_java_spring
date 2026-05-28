package pe.edu.tecsup.tienda.demo.Controller;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Date;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import pe.edu.tecsup.tienda.demo.Repositories.ProductoRepository;
import pe.edu.tecsup.tienda.demo.entities.Categoria;
import pe.edu.tecsup.tienda.demo.entities.Producto;
import pe.edu.tecsup.tienda.demo.services.CategoriaService;
import pe.edu.tecsup.tienda.demo.services.ProductoService;
@Slf4j // LONBOK
@Controller // Declaramos a spring que aqui esta el controlador
@RequestMapping("/productos") //La solicitud http
public class ProductoController {

    //conecta con application.properties y lo mete en la var STOREGEPATH
    @Value("${app.storage.path}")
    private String STORAGEPATH;

    //TRAEMOS LAS INTERFACES DE SERVICES
    private CategoriaService categoriaService;
    private ProductoService productoService;

    @Autowired
    private ProductoRepository productoRepository;

    //CONTRUCTOR DE INTERFACES
    public ProductoController(CategoriaService categoriaService, ProductoService productoService) {
        this.categoriaService = categoriaService;
        this.productoService = productoService;
    }

    @GetMapping()
    public String index(@RequestParam(name = "search", required = false) String search, Model model) throws Exception {
        log.info("call index() - search: " + search);

        List<Producto> productos;
        // Si el usuario escribió algo en la barra, filtramos
        if (search != null && !search.isEmpty()) {
            productos = productoService.searchByName(search);
        } else {
            // Si la barra está vacía, cargamos todo por defecto
            productos = productoService.obtenerProducto();
        }

        model.addAttribute("productos", productos);
        model.addAttribute("search", search); // Mantiene el texto en la cajita al recargar
        return "productos/index";
    }

    //Metodo para renderizar las iagenes
    @GetMapping("/images/{filename:.+}")
    public ResponseEntity<Resource> images(@PathVariable String filename) throws Exception {
        log.info("call images(filename: " + filename + ")");
        Path path = Paths.get(STORAGEPATH).resolve(filename);
        log.info("Path: " + path);
        if (!Files.exists(path)) {
            return ResponseEntity.notFound().build();
        }
        Resource resource = new UrlResource(path.toUri());
        log.info("Resource: " + resource);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                .header(HttpHeaders.CONTENT_TYPE, Files.probeContentType(Paths.get(STORAGEPATH).resolve(filename)))
                .header(HttpHeaders.CONTENT_LENGTH, String.valueOf(resource.contentLength()))
                .body(resource);
    }

    //Crear producto
    @GetMapping("/create") //Solicitud para retornar la interfaz producto/create
    //Clase publica creacion de objeto
    //Creamos la clase publica create con un modelo
    public String create(Model model) throws Exception {
        log.info("call create()");
        //Generamos lista categoria y la llenamos con todas las categorias
        List<Categoria> categorias = categoriaService.findAll();
        model.addAttribute("categorias", categorias);
        //Creamos un objeto vacio llamado producto
        Producto producto = new Producto();
        //Mandamos el objeto vacio al html para su respecctivo llenado de datos
        model.addAttribute("producto", producto);
        return "productos/create";
    }

    //NECESITO EXPLICACON TODO
    //No comprendo podemos dejarlo al final? solo mencionamos que hace
    @PostMapping("/store")
    public String store(@ModelAttribute("producto") Producto producto,
                        Errors errors,
                        @RequestParam("file") MultipartFile file,
                        RedirectAttributes redirectAttrs) throws Exception {
        log.info("call store(producto: " + producto + ")");
        if (file != null && !file.isEmpty()) {
            String filename = System.currentTimeMillis() + file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
            producto.setImagen_nombre(filename);
            if (Files.notExists(Paths.get(STORAGEPATH))) {
                Files.createDirectories(Paths.get(STORAGEPATH));
            }
            Files.copy(file.getInputStream(), Paths.get(STORAGEPATH).resolve(filename), StandardCopyOption.REPLACE_EXISTING);
        }
        producto.setCreado(new Date());
        producto.setEstado(1);
        productoService.save(producto);
        redirectAttrs.addFlashAttribute("success", "¡Producto registrado con éxito!");
        return "redirect:/productos";
    }

    //Detalla por favor
    @GetMapping("/edit/{id}")
    //edit que es es una variable porque si es declara el id y un objeto model
    //pathVariable que hace
    public String edit(@PathVariable Long id, Model model) throws Exception {
        log.info("edit edit(id: " + id + ")");
        // Trae todas las categorías para llenar el combo desplegable
        // (Select) del HTML
        List<Categoria> categorias = categoriaService.findAll();
        //Llena la lista a "categorias otra vez nose que es"
        model.addAttribute("categorias", categorias);
        //Creamos un objeto productos y ¿Mediante el id buscamos el producto?
        Producto producto = productoService.findById(id);
        //Llenamos el objeto producto dentro de "Producto"
        model.addAttribute("producto", producto);
        return "productos/edit"; //Retornamos la carpeta edit
    }

    //NECESITO EXPLICACON TODO
    //La solicitup de actualizar
    @PostMapping("/update")
    //Declaramos update misma pregunta que en edit pero si es una variable
    //declaramos @ModelAttribute("producto") y creamos un objeto
    public String update(@ModelAttribute("producto") Producto producto,
                         Errors errors, //Explicacion
                         @RequestParam("file") MultipartFile file, //Explicacion
                         RedirectAttributes redirectAttrs) throws Exception {
        log.info("call update(producto: " + producto + ")");
        if (file != null && !file.isEmpty()) {
            String filename = System.currentTimeMillis() + file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
            producto.setImagen_nombre(filename);
            if (Files.notExists(Paths.get(STORAGEPATH))) {
                Files.createDirectories(Paths.get(STORAGEPATH));
            }
            Files.copy(file.getInputStream(), Paths.get(STORAGEPATH).resolve(filename), StandardCopyOption.REPLACE_EXISTING);
        }
        productoService.save(producto);
        redirectAttrs.addFlashAttribute("success", "¡Producto actualizado con éxito!");
        return "redirect:/productos";
    }

    //La solicitud de eliminar por id
    @GetMapping("/delete/{id}")
    //Declaramos la ¿variable? llenamos @PathVariable que su id el log
    //RedirectAttributes redirectAttrs "no entiendo"
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttrs) throws Exception {
        log.info("edit delete(id: " + id + ")");
        //Usamos la interfaz para traer deleteById(id)
        productoService.deleteById(id);
        //Explicacion creo que imprime datos?
        redirectAttrs.addFlashAttribute("success", "¡Producto eliminado correctamente!");
        return "redirect:/productos";
    }

    //Metodo de mostrar
    @GetMapping("/show/{id}")
    public String show(@PathVariable Long id, Model model) throws Exception {
        log.info("call show(id: " + id + ")");
        Producto producto = productoService.findById(id); // Busca el producto por ID
        model.addAttribute("producto", producto); // Lo mete en la mochila
        return "productos/show"; // Busca el archivo show.html
    }
}