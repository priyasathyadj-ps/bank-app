package com.bankapp.account_service;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService service;

    @PostMapping
    public Account create(@RequestBody Account acc){
        return service.create(acc);
    }

    @GetMapping("/{id}")
    public Account get(@PathVariable Long id){
        return service.get(id);
    }
}
