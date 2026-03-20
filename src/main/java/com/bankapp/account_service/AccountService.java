package com.bankapp.account_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository repo;

    public Account create(Account acc) {
        return repo.save(acc);



    }

}
