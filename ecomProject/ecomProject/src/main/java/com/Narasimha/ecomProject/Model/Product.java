package com.Narasimha.ecomProject.Model;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Date;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Component
public class Product {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private int id;
 private String name;
 private String brand;
 private BigDecimal price;
 @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "DD-MM-YYYY")
 private Date releaseDate;
 private String description;
 private String category;
 private boolean productAvailable;
 private int stockQuantity;

 private String ImageName;
 private String ImageType;
 @Lob
 private byte[] ImageData;

}
