package com.example.ecommerce.web;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repo.ProductRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductRepo repo;
    public ProductController(ProductRepo repo) {this.repo = repo;}

    @GetMapping
    public Page<Product> list(@RequestParam(required=false) String category, Pageable pageable) {
        if (category == null || category.isBlank()) return repo.findAll(pageable);
        return repo.findByCategoryIgnoreCase(category, pageable);
    }

    @PostMapping public Product create(@RequestBody Product p) {return repo.save(p);}
}
