package org.example.caraplication.repository;

import org.example.caraplication.entity.CarModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarModelRepostry extends JpaRepository<CarModel , Long> {
}
