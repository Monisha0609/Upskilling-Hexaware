package com.hexa.trs.repository;

import com.hexa.trs.model.CustomerPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerPlanRepository extends JpaRepository<CustomerPlan,Integer> {
}