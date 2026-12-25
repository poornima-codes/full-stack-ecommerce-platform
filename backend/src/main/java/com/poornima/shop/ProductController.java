package com.poornima.shop;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins="http://localhost:5174")
public class ProductController {
    private final ProductRepository repo;
    public ProductController(ProductRepository repo){this.repo=repo;}
    @GetMapping public List<Product> list(@RequestParam(required=false) String q,@RequestParam(required=false) String category){
        List<Product> result;
        if(q!=null && !q.isBlank()) result=repo.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(q.trim(),q.trim());
        else if(category!=null && !category.isBlank()) result=repo.findByCategoryIgnoreCase(category.trim());
        else result=repo.findAll();
        if(category!=null && !category.isBlank() && q!=null && !q.isBlank())
            result=result.stream().filter(p->p.getCategory().equalsIgnoreCase(category.trim())).toList();
        return result;
    }
    @GetMapping("/{id}") public Product get(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));}
}
