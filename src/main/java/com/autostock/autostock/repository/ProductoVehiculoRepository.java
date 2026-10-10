package com.autostock.autostock.repository;

import com.autostock.autostock.entity.ProductoVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoVehiculoRepository
        extends JpaRepository<ProductoVehiculo, Long> {
}