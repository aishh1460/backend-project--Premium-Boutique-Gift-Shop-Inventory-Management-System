
package com.pbgs.ims.controller;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.pbgs.ims.model.StockMovement;
import com.pbgs.ims.repository.StockMovementRepository;

@RestController
@RequestMapping("/api/stockmovements")
public class StockMovementController {
 private final StockMovementRepository repo;
 public StockMovementController(StockMovementRepository repo){ this.repo = repo; }

 @PostMapping
 public StockMovement create(@RequestBody StockMovement s){ return repo.save(s); }

 @GetMapping
 public List<StockMovement> all(){ return repo.findAll(); }

 @GetMapping("/{id}")
 public StockMovement get(@PathVariable Long id){ return repo.findById(id).orElseThrow(); }
}
