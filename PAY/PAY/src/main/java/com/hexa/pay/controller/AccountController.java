package com.hexa.pay.controller;

import com.hexa.pay.dto.AccountDto;
import com.hexa.pay.model.Account;
import com.hexa.pay.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping("/add/{customerId}")
    public Account postAccount(@PathVariable int customerId,
                               @Valid @RequestBody AccountDto accountDto){
        return accountService.add(customerId, accountDto);
    }
}
