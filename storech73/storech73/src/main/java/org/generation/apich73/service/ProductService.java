package org.generation.apich73.service;
// EL service: contiene la lógica del negocio
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.generation.apich73.DTO.ProductRequest;
import org.generation.apich73.DTO.ProductResponse;
import org.generation.apich73.exception.ProductNotFoundException;
import org.generation.apich73.model.Product;
import org.generation.apich73.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.awt.color.ProfileDataException;
import java.util.List;

import static org.apache.tomcat.jni.SSLConf.apply;

// Anotacipon que le indica a Spring, que será la capa del servicio,y su responsaiblidad es contener la lógica dle negocio.



@Service
public class ProductService {
             private final ProductRepository repository;

             public ProductService(ProductRepository repository) {

               this.repository = repository;
    }

    public List<ProductResponse> findAll(){
                 return repository.findAll().stream().map(ProductResponse::from).toList(); //SQL generada por Hibernate.
    }
    //Metodo que muestra producto por ID
    public ProductResponse findId(Long id){
                 return ProductResponse.from(requiere(id));
    }
    // Método que valida la existencia  de un producto por ID
    private Product requiere(Long id){
                 return repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    //Registra producto -> Método create
    @Transactional
    public ProductResponse create(ProductRequest r){
                 Product p=new Product();
                 apply(p, r);
                 return ProductResponse.from(repository.save(p));

    }

    //Eliminar un producto -> Método delete
    @Transactional
    public void delete(Long id){
                 repository.delete(requiere(id));
    }


    private void apply(Product p, ProductRequest r){
                 p.setName(r.name());
                 p.setDescription(r.description());
                 p.setPrice(r.price());
    }

    public ProductResponse update(Long id, @Valid ProductRequest request) {
    }
}

