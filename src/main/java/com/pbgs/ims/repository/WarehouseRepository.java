package com.pbgs.ims.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pbgs.ims.model.Warehouse;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {

    // used by /location/{location}
    List<Warehouse> findByLocationIgnoreCase(String location);

    // used by /location/{location}/name/{name}
    List<Warehouse> findByNameAndLocationIgnoreCase(String name, String location);
}
