package com.poornima.shop;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name="products")
public class Product {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank @Size(max=140) private String name;
    @NotBlank @Size(max=2000) private String description;
    @NotBlank @Size(max=60) private String category;
    @NotNull @DecimalMin("0.01") @Digits(integer=8,fraction=2) private BigDecimal price;
    @NotNull @Min(0) private Integer stock;
    @Size(max=500) private String imageUrl;
    public Product() {}
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getCategory(){return category;} public void setCategory(String v){category=v;}
    public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
    public Integer getStock(){return stock;} public void setStock(Integer v){stock=v;}
    public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
}
