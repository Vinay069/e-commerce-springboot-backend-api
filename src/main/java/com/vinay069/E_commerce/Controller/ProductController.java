package com.vinay069.E_commerce.Controller;

import com.vinay069.E_commerce.Model.Product;
import com.vinay069.E_commerce.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
//@CrossOrigin(origins = "http://localhost:4200")
@CrossOrigin("*")
public class ProductController {
    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @GetMapping("/greet")
    public ResponseEntity<String> greet() {
        return ResponseEntity.ok("Hello Vinay");
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAppProducts(){
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);

    }

    @GetMapping("/{prodId}")
    public ResponseEntity<Product> getProductById(@PathVariable int prodId){
//        System.out.println("getProductById: "+ );
        Product product = productService.getById(prodId);
        if (product != null){
            return new ResponseEntity<>(product,HttpStatus.OK);
        }
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(
            @RequestBody Product prod) {

        Product savedProduct =
                productService.addProduct(prod);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedProduct);
    }

    @PutMapping
    public ResponseEntity<Product> updateProduct(
            @RequestBody Product prod) {

        Product updatedProduct =
                productService.updateProduct(prod);

        return ResponseEntity.ok(
                updatedProduct
        );
    }

    @DeleteMapping("/{prodId}")
    public ResponseEntity<Void> deleteProductById(
            @PathVariable int prodId){

        productService.deleteById(prodId);

        return ResponseEntity.noContent().build();
    }
//
//    @GetMapping("/search")
//    public ResponseEntity<Product> searchProduct(@RequestParam)
}