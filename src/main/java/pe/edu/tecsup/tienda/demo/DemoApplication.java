package pe.edu.tecsup.tienda.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
// ESTA LÍNEA ES LA MAGIA: Obliga a Spring a leer tu controlador

public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
}