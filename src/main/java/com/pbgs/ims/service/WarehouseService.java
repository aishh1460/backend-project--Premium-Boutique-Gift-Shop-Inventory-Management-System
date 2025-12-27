package com.pbgs.ims.service;

import java.util.List;
import com.pbgs.ims.model.Warehouse;

public interface WarehouseService {

    Warehouse addWarehouse(Warehouse warehouse);

    List<Warehouse> getAllWarehouses();

    Warehouse getWarehouseById(Long id);

    Warehouse updateWarehouse(Long id, Warehouse warehouse);

    List<Warehouse> getByLocation(String location);

    List<Warehouse> getByLocationAndName(String location, String name);
}

