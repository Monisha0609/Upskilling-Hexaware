package com.hexa.pay.mapper;

import com.hexa.pay.dto.AccountDto;
import com.hexa.pay.model.Account;
import org.springframework.stereotype.Component;


import java.util.ArrayList;
import java.util.List;

@Component
public class AccountMapper {

    public AccountDto fromEntityToDto(Account account) { // single object conversion
        AccountDto dto = new AccountDto(
                account.getAccountId(),
                account.getBalance(),
                account.getAccountType().name()
        );
        return dto;
    }

    public List<AccountDto> fromEntityListToDtoList(List<Account> list) { // list to list conversion
        List<AccountDto> listDto = new ArrayList<>();
        list.forEach(a -> {
            AccountDto dto = fromEntityToDto(a);
            listDto.add(dto);
        });
        return listDto;
    }
}
