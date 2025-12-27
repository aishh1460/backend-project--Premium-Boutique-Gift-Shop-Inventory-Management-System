
package com.pbgs.ims.controller;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.pbgs.ims.model.StockEntry;
import com.pbgs.ims.repository.StockEntryRepository;

@RestController
@RequestMapping("/api/stockentries")
public class StockEntryController {
 private final StockEntryRepository repo;
 public StockEntryController(StockEntryRepository repo){ this.repo = repo; }

 @PostMapping
 public StockEntry create(@RequestBody StockEntry s){ return repo.save(s); }

 @GetMapping
 public List<StockEntry> all(){ return repo.findAll(); }

 @GetMapping("/{id}")
 public StockEntry get(@PathVariable Long id){ return repo.findById(id).orElseThrow(); }
}
