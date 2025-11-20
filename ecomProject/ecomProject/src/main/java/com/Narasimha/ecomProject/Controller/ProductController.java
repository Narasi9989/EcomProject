package com.Narasimha.ecomProject.Controller;


import com.Narasimha.ecomProject.Model.Product;
import com.Narasimha.ecomProject.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
@CrossOrigin
@RequestMapping("/api")
@RestController
public class ProductController {
    @Autowired
    private ProductService service;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts(){

        return new ResponseEntity<>(service.getProducts(), HttpStatus.OK);
    }
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile) throws IOException {
    Product prod = service.addProduct(product,imageFile);
    try{
        return new ResponseEntity<>(prod,HttpStatus.CREATED);
    }
    catch(Exception e){
        return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);

    }
    }
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id ){
     Product product = service.getProuductById(id);

     if(product !=null){
         return new ResponseEntity<>(service.getProuductById(id),HttpStatus.OK);
     }
     else{
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
     }

    }
    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte[]> getImageById(@PathVariable int id){
        Product product =service.getProuductById(id);
        byte[] ImageFile= product.getImageData();
        return ResponseEntity.ok().contentType(MediaType
                .valueOf(product.getImageType()))
                .body(ImageFile);
    }
    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id, @RequestPart Product product, @RequestPart MultipartFile imageFile ) throws IOException {
        Product product1 = service.updateProduct(id,product,imageFile);

        if(product1!=null){
            return new ResponseEntity<>("product updated successfully",HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("failed to update",HttpStatus.NOT_FOUND);
        }

    }
    @DeleteMapping("product/{id}")
     public ResponseEntity<String> deleteProduct(@PathVariable int id){
        Product product =service.getProuductById(id);

        if(product!=null){
            service.deleteProduct(id);
            return new ResponseEntity<>("product deleted successfully ",HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Failed to delete the product", HttpStatus.BAD_REQUEST);

        }
     }
     @GetMapping("/products/search")
     public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword){
        List<Product> products = service.searchProducts(keyword);

        return new ResponseEntity<>(products,HttpStatus.OK);
     }
}
