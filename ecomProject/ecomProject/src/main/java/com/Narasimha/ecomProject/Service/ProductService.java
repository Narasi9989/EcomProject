package com.Narasimha.ecomProject.Service;


import com.Narasimha.ecomProject.Model.Product;
import com.Narasimha.ecomProject.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepo repo;

    public List<Product> getProducts() {
        return repo.findAll();
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
   product.setImageName(imageFile.getOriginalFilename());
   product.setImageType(imageFile.getContentType());
   product.setImageData(imageFile.getBytes());

   return  repo.save(product);

    }

    public Product getProuductById(int id) {
        return repo.findById(id).orElse(null);
    }


    public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
       product.setImageType(imageFile.getContentType());
       product.setImageName(imageFile.getOriginalFilename());
       product.setImageData(imageFile.getBytes());

        return repo.save(product);
    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }

    public List<Product> searchProducts(String keyword) {
        return repo.searchProducts(keyword);

    }
}
