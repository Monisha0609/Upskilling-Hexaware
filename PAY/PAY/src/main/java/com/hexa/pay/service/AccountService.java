package com.hexa.pay.service;

import com.hexa.pay.dto.AccountDto;
import com.hexa.pay.enums.AccountType;
import com.hexa.pay.model.Account;
import com.hexa.pay.model.Customer;
import com.hexa.pay.repository.AccountRepository;

import com.hexa.pay.repository.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public AccountService(AccountRepository accountRepository,CustomerRepository customerRepository) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }

    public Account add(Account account) {
        return accountRepository.save(account);
    }

    public Account add(int customerId, AccountDto accountDto) {
        AccountType accountType = AccountType.valueOf(accountDto.getAccountType());
        Customer customer = customerRepository
                .findById(customerId)
                .orElseThrow(()->new RuntimeException("Customer Not Found"));

        Account account = new Account();
        account.setBalance(accountDto.getBalance());
        account.setAccountType(accountType);

        return accountRepository.save(account);

    }
}

