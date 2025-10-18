package com.hexa.trs.controller;

import com.hexa.trs.dto.CustomerPlanDto;
import com.hexa.trs.model.Customer;
import com.hexa.trs.model.CustomerPlan;
import com.hexa.trs.model.Plan;
import com.hexa.trs.service.CustomerPlanService;
import com.hexa.trs.service.CustomerService;
import com.hexa.trs.service.PlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer/plan")
public class CustomerPlanController {

    @Autowired
    private CustomerService customerService;
    @Autowired
    private PlanService planService;
    @Autowired
    private CustomerPlanService customerPlanService;

    @PostMapping("/add/{customerId}/{planId}")
    public CustomerPlan add(@PathVariable int customerId,
                            @PathVariable int planId){
        //Step 1: validate and fetch Customer by customerId
        Customer customer = customerService.getById(customerId);
        //Step 2: validate and fetch Plan by planId
        Plan plan = planService.getById(planId);

        return customerPlanService.add(customer,plan);

    }

    @GetMapping("/all")
    public List<CustomerPlanDto> getCustomerWithPlanDetails(){
        return customerPlanService.getCustomerWithPlanDetails();
    }
}