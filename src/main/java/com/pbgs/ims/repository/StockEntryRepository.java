
package com.pbgs.ims.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.pbgs.ims.model.StockEntry;

public interface StockEntryRepository extends JpaRepository<StockEntry, Long> {}
