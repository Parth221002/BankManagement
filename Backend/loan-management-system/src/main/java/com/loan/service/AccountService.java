package com.loan.service;
import com.loan.model.Account;
import com.loan.model.User;
import com.loan.repository.AccountRepository;
import com.loan.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private UserRepository userRepository;

    public Account registerAccount(Account account) {
        Long userId = account.getUser().getId(); // or however you're sending userId

        // Fetch user from DB
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Set the user in the account
        account.setUser(user);

        // Save the account
        return accountRepository.save(account);
    }
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }


    public Optional<Account> getAccountById(Long id) {
        return accountRepository.findById(id);
    }

    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }


    public Account updateAccount(Long id, Account account) {
        return accountRepository.findById(id).map(existingAccount -> {
            existingAccount.setAccountType(account.getAccountType());
            existingAccount.setBalance(account.getBalance());
            existingAccount.setStartDate(account.getStartDate());
            existingAccount.setPin(account.getPin());
            existingAccount.setUser(account.getUser());
            return accountRepository.save(existingAccount);
        }).orElseThrow(() -> new RuntimeException("Account not found with ID: " + id));
    }

    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }
}
