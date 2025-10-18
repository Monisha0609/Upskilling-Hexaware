package com.hexa.pay.service;

import com.hexa.pay.dto.AccountDto;
import com.hexa.pay.dto.CustomerDto;
import com.hexa.pay.enums.AccountType;
import com.hexa.pay.model.Account;
import com.hexa.pay.model.Customer;
import com.hexa.pay.repository.AccountRepository;
import com.hexa.pay.repository.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;

    public CustomerService(CustomerRepository customerRepository, AccountRepository accountRepository) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
    }

    public Customer add(Customer customer) {

        Account data =customer.getAccount();
        Account account = new Account();
        account.setBalance(data.getBalance());
        account.setAccountType(data.getAccountType());
        Account saveAccount = accountRepository.save(account);

        customer.setAccount(saveAccount);
        return customerRepository.save(customer);
    }


    }








        /*public Customer addCustomerWithAccount(CustomerDto customerDto){
            Customer customer = new Customer();
            customer.setName(customerDto.getName());
            customer.setCity(customerDto.getCity());

            Customer savedCustomer = customerRepository.save(customer);

            // 2️⃣ Create and link Account
            if (customerDto.getAccountDto() != null) {
                Account account = new Account();
                account.setBalance(customerDto.getAccountDto().getBalance());
                account.setAccountType(AccountType.valueOf(customerDto.getAccountDto().getAccountType()));

                return accountRepository.save(account);
            }*/








