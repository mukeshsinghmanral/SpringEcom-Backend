package org.manral.springecom.controller;

import org.manral.springecom.model.Product;
import org.manral.springecom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(productService.getAllProducts(),HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<?> getProduct(@PathVariable("id") int id){
        Product product= productService.getProduct(id);
        Map<String, Object> response = new HashMap<>();
        if(product!=null) {
            response.put("message", "Product found successfully");
            response.put("data", product);

            return ResponseEntity.ok(response);
        }else{

            response.put("message", "Product not found with id: " + id);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }


    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart("product") Product product, @RequestPart("image")MultipartFile image) throws IOException {
      return new ResponseEntity<>(productService.addOrUpdateProduct(product,image),HttpStatus.CREATED);
    }

    @PutMapping("/product/{productId}")
    public ResponseEntity<?> addOrUpdateProduct(@PathVariable("productId") int id,@RequestPart("product") Product product, @RequestPart("image") MultipartFile image) throws IOException {
        product.setId(id);
        return new ResponseEntity<>(productService.addOrUpdateProduct(product,image),HttpStatus.OK);
    }

    @DeleteMapping("/product/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable("productId") int id){

        return new ResponseEntity<>(productService.deleteProduct(id),HttpStatus.OK);
    }

    @GetMapping("/product/search")
    public ResponseEntity<?> searchProducts(@RequestParam String keyword){
       return new ResponseEntity<>(productService.searchProducts(keyword),HttpStatus.OK);
    }


}
