package com.ibm.hellobatch.repository;

import com.ibm.hellobatch.model.Coffee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoffeeRepository extends JpaRepository<Coffee, Long> {
}
