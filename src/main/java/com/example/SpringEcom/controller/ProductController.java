package com.example.SpringEcom.controller;

import com.example.SpringEcom.model.Product;
import com.example.SpringEcom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.ACCEPTED);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id){
        Product product = service.getProductById(id);
        if(product!=null){
            return new ResponseEntity<>(product, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/product/{productId}/image") //to fetch the image of the product
    public ResponseEntity<byte[]> getImageByProductById(@PathVariable int productId)
    {
        Product product=service.getProductById(productId);
        return new ResponseEntity<>(product.getImageData(), HttpStatus.OK);
    }

    @PostMapping("/product") //to upload an image of the product
    public ResponseEntity<?> addOrUpdateProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile ){
        try{
            Product savedProduct = service.addOrUpdateProduct(product, imageFile);
            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
        }
        catch(IOException e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<?> addOrUpdateProductById(@PathVariable int id, @RequestPart Product product, @RequestPart MultipartFile imageFile)
    {
        try{
            Product updatedProduct = service.addOrUpdateProduct(product, imageFile);
            return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<?> deleteById(@PathVariable int id){
        Product deletedProduct=service.getProductById(id);
        if(deletedProduct!=null)
        {
            service.deleteById(id);
            return new ResponseEntity<>(deletedProduct, HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("product not found", HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
        List<Product> product=service.searchProduct(keyword);
        try{
            return new ResponseEntity<>(product, HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(product, HttpStatus.BAD_REQUEST);
        }
    }


}

