
package com.pbgs.ims.controller;
import java.util.List;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;
import com.pbgs.ims.model.Category;
import com.pbgs.ims.repository.CategoryRepository;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
 private final CategoryRepository repo;
 public CategoryController(CategoryRepository repo){ this.repo = repo; }

 @PostMapping
 public Category create(@RequestBody Category c){ return repo.save(c); }

 @GetMapping
 public List<Category> all(){ return repo.findAll(); }

 @GetMapping("/{id}")
 public Category get(@PathVariable Long id){ return repo.findById(id).orElseThrow(); }

 @PutMapping("/{id}")
 public Category update(@PathVariable Long id, @RequestBody Category c){
  c.setCategoryId(id);
  return repo.save(c);
 }

 @GetMapping("/paged")
 public Page<Category> paged(@RequestParam int page, @RequestParam int size){
  return repo.findAll(PageRequest.of(page, size));
 }
}
