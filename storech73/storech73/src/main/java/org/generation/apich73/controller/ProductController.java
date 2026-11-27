package org.generation.apich73.controller;
// Importamos SpringWeb:- SpringMVC - Asocia a peticiones de tipo GET con métodos de JAVA
import jakarta.validation.Valid;
import org.generation.apich73.DTO.ProductRequest;
import org.generation.apich73.DTO.ProductResponse;
import org.generation.apich73.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.generation.apich73.model.Product;

import java.awt.print.PageFormat;
import java.net.URI;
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
    public List<ProductResponse> findAll(){

        return service.findAll();
    }

    @GetMapping("/{id}")
    public ProductResponse findId(@PathVariable("id") Long id){
        return service.findId(id);
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request){
        ProductResponse ressult=service.create(request);
        return ResponseEntity.created(URI.create("/api/products"+ressult.id())).body(ressult);
    }

    @PutMapping
    public ProductResponse update(@PathVariable("id")Long id, @Valid @RequestBody ProductRequest request){
        return service.update(id, request);
    }

    @DeleteMapping("/id")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
