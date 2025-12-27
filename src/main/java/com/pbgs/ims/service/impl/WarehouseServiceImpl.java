package com.pbgs.ims.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pbgs.ims.model.Warehouse;
import com.pbgs.ims.repository.WarehouseRepository;
import com.pbgs.ims.service.WarehouseService;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Override
    public Warehouse addWarehouse(Warehouse warehouse) {
        return warehouseRepository.save(warehouse);
    }

    @Override
    public List<Warehouse> getAllWarehouses() {
        return warehouseRepository.findAll();
    }

    @Override
    public Warehouse getWarehouseById(Long id) {
        return warehouseRepository.findById(id).orElse(null);
    }

    @Override
    public Warehouse updateWarehouse(Long id, Warehouse warehouse) {
        Warehouse existing = warehouseRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(warehouse.getName());
        existing.setLocation(warehouse.getLocation());

        return warehouseRepository.save(existing);
    }

    @Override
    public List<Warehouse> getByLocation(String location) {
        return warehouseRepository.findByLocationIgnoreCase(location);
    }

    @Override
    public List<Warehouse> getByLocationAndName(String location, String name) {
        return warehouseRepository.findByNameAndLocationIgnoreCase(name, location);
    }
}
