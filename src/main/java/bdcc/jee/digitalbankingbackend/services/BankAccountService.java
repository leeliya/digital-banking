package bdcc.jee.digitalbankingbackend.services;

import bdcc.jee.digitalbankingbackend.dtos.CustomerDTO;
import bdcc.jee.digitalbankingbackend.entities.BankAccount;
import bdcc.jee.digitalbankingbackend.entities.CurrentAccount;
import bdcc.jee.digitalbankingbackend.entities.Customer;
import bdcc.jee.digitalbankingbackend.entities.SavingAccount;
import bdcc.jee.digitalbankingbackend.exceptions.BalanceNotSufficientException;
import bdcc.jee.digitalbankingbackend.exceptions.BankAccountNotFoundException;
import bdcc.jee.digitalbankingbackend.exceptions.CustomerNotFoundException;

import java.util.List;

public interface BankAccountService {
    CustomerDTO saveCustomer(CustomerDTO customerDTO);
    CurrentAccount saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) throws CustomerNotFoundException;
    SavingAccount saveSavingBankAccount(double initialBalance, double interestRate, Long customerId) throws CustomerNotFoundException;
    List<CustomerDTO> listCustomers();
    BankAccount getBankAccount(String accountId) throws BankAccountNotFoundException;
    void debit(String accountId, double amount, String description) throws BankAccountNotFoundException, BalanceNotSufficientException;
    void credit(String accountId, double amount, String description) throws BankAccountNotFoundException;
    void transfer(String fromAccountId, String toAccountId, double amount) throws BankAccountNotFoundException, BalanceNotSufficientException;

    List<BankAccount> listBankAccounts();

    CustomerDTO getCustomer(Long customerId) throws CustomerNotFoundException;

    CustomerDTO updateCustomer(CustomerDTO customerDTO);

    void deleteCustomer(Long customerId) throws CustomerNotFoundException;
}
