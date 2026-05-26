package com.financetracker.finance_tracker.service;

import com.financetracker.finance_tracker.dto.AccountDTO;
import com.financetracker.finance_tracker.exception.ResourceNotFoundException;
import com.financetracker.finance_tracker.model.Account;
import com.financetracker.finance_tracker.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
    }

    public Account createAccount(AccountDTO dto) {
        Account account = new Account();
        account.setName(dto.getName());
        account.setType(dto.getType());
        account.setBalance(dto.getBalance());
        account.setCurrency(dto.getCurrency());
        account.setDescription(dto.getDescription());
        return accountRepository.save(account);
    }

    public Account updateAccount(Long id, AccountDTO dto) {
        Account account = getAccountById(id);
        account.setName(dto.getName());
        account.setType(dto.getType());
        account.setBalance(dto.getBalance());
        account.setCurrency(dto.getCurrency());
        account.setDescription(dto.getDescription());
        return accountRepository.save(account);
    }

    public void deleteAccount(Long id) {
        getAccountById(id);
        accountRepository.deleteById(id);
    }
}