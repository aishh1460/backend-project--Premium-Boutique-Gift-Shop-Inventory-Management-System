
package com.pbgs.ims.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.pbgs.ims.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {}
