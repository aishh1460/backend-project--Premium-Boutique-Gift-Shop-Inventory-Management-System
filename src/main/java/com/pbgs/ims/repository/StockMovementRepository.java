
package com.pbgs.ims.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.pbgs.ims.model.StockMovement;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {}
