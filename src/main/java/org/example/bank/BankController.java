package org.example.bank;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/bank")
public class BankController {

    private final Map<Integer, BankAccount> accountMap = new HashMap<>();

    @PostMapping("/create")
    public String createAccount(@RequestParam int accountNumber, @RequestParam String accountHolder) {
        if (accountMap.containsKey(accountNumber)) {
            return "Account already exists.";
        }
        accountMap.put(accountNumber, new BankAccount(accountNumber, accountHolder));
        return "Account created.";
    }

    @PostMapping("/deposit")
    public String deposit(@RequestParam int accountNumber, @RequestParam double amount) {
        BankAccount account = accountMap.get(accountNumber);
        if (account == null) return "Account not found.";
        account.deposit(amount);
        return "Deposit successful.";
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam int accountNumber, @RequestParam double amount) {
        BankAccount account = accountMap.get(accountNumber);
        if (account == null) return "Account not found.";
        return account.withdraw(amount);
    }

    @GetMapping("/get")
    public BankAccount getAccount(@RequestParam int accountNumber) {
        return accountMap.get(accountNumber);
    }

    @DeleteMapping("/remove")
    public String removeAccount(@RequestParam int accountNumber) {
        if (accountMap.remove(accountNumber) != null) return "Account removed.";
        return "Account not found.";
    }
}
