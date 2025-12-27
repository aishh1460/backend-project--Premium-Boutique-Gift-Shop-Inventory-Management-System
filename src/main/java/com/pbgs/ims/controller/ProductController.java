
package com.pbgs.ims.controller;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.pbgs.ims.model.Product;
import com.pbgs.ims.repository.ProductRepository;

@RestController
@RequestMapping("/api/products")
public class ProductController {
 private final ProductRepository repo;
 public ProductController(ProductRepository repo){ this.repo = repo; }

 @PostMapping
 public Product create(@RequestBody Product p){ return repo.save(p); }

 @GetMapping
 public List<Product> all(){ return repo.findAll(); }

 @GetMapping("/{id}")
 public Product get(@PathVariable Long id){ return repo.findById(id).orElseThrow(); }

 @PutMapping("/{id}")
 public Product update(@PathVariable Long id, @RequestBody Product p){
  p.setProductId(id);
  return repo.save(p);
 }

 @GetMapping("/search")
 public List<Product> search(@RequestParam String name){
  return repo.findByProductNameContainingIgnoreCase(name);
 }

 @GetMapping("/category/{cid}")
 public List<Product> byCategory(@PathVariable Long cid){
  return repo.findByCategory_CategoryId(cid);
 }
}
