package bdcc.jee.digitalbankingbackend.services;

import bdcc.jee.digitalbankingbackend.entities.BankAccount;
import bdcc.jee.digitalbankingbackend.entities.CurrentAccount;
import bdcc.jee.digitalbankingbackend.entities.Customer;
import bdcc.jee.digitalbankingbackend.entities.SavingAccount;
import bdcc.jee.digitalbankingbackend.exceptions.BalanceNotSufficientException;
import bdcc.jee.digitalbankingbackend.exceptions.BankAccountNotFoundException;
import bdcc.jee.digitalbankingbackend.exceptions.CustomerNotFoundException;

import java.util.List;

public interface BankAccountService {
    Customer saveCustomer(Customer customer);
    CurrentAccount saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) throws CustomerNotFoundException;
    SavingAccount saveSavingBankAccount(double initialBalance, double interestRate, Long customerId) throws CustomerNotFoundException;
    List<Customer> listCustomers();
    BankAccount getBankAccount(String accountId) throws BankAccountNotFoundException;
    void debit(String accountId, double amount, String description) throws BankAccountNotFoundException, BalanceNotSufficientException;
    void credit(String accountId, double amount, String description) throws BankAccountNotFoundException;
    void transfer(String fromAccountId, String toAccountId, double amount) throws BankAccountNotFoundException, BalanceNotSufficientException;

    List<BankAccount> listBankAccounts();
}
