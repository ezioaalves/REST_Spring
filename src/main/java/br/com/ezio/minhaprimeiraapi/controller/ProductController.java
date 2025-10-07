package br.com.ezio.minhaprimeiraapi.controller;

import br.com.ezio.minhaprimeiraapi.models.Product;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.stream.Collectors;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController{
    private List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    @GetMapping
    public List<Product> listAll(){
        return products;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> searchId(@PathVariable Long id) {
        for (Product product : products){
            if (product.getId().equals(id)){
                return ResponseEntity.ok(product);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchName(@RequestParam String name){
        List<Product> productsFound = products.stream().filter(product -> product.getName().toLowerCase().contains(name.toLowerCase())).collect(Collectors.toList());
        if (productsFound.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(productsFound);
    }

    @PostMapping
    public ResponseEntity<Product> add(@RequestBody Product newProduct) {
        newProduct.setId(nextId);
        nextId++;
        products.add(newProduct);
        return ResponseEntity.status(HttpStatus.CREATED).body(newProduct);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Product> edit(@PathVariable Long id, @RequestBody Product productEdited){
        for (int i = 0; i < products.size(); i++){
            Product product = products.get(i);

            if (product.getId().equals(id)){
                product.setName(productEdited.getName());
                product.setPrice(productEdited.getPrice());
                product.setQuantity(productEdited.getQuantity());

                return ResponseEntity.ok(product);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remove(@PathVariable Long id){
        boolean removed = products.removeIf(product -> product.getId().equals(id));

        if (removed){
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.notFound().build();
        }
    }

}


