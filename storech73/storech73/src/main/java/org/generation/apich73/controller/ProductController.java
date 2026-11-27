package org.generation.apich73.controller;
// Importamos SpringWeb:- SpringMVC - Asocia a peticiones de tipo GET con métodos de JAVA
import org.generation.apich73.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping; // Asociar con un método
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.generation.apich73.model.Product;
import java.util.List;

@RestController// Indica a Spring que esta clase funcionara como un Controlador REST, recibe y etiende peticiones.
@RequestMapping("/api/products") //Asociar peticiones de tipo HTTP, nos permite establecer rutas base(endpounts).
public class ProductController {
    private final ProductService service;
    // Inyección de dependencias
    @Autowired // Anotación para trabajar con un único constructor.
    public ProductController(ProductService service){

        this.service = service ;
    }

    @GetMapping//Permite asociar un método de tipo GET (Obtener)
    public List<Product> findAll(){
        return service.findAll();
    }
}
