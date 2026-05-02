package com.alphaCoder.pranshu.springBootWebTutorial.repositories;

import com.alphaCoder.pranshu.springBootWebTutorial.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
}
