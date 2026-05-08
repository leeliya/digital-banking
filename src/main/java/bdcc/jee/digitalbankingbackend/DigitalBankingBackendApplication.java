package bdcc.jee.digitalbankingbackend;

import bdcc.jee.digitalbankingbackend.dtos.BankAccountDTO;
import bdcc.jee.digitalbankingbackend.dtos.CurrentBankAccountDTO;
import bdcc.jee.digitalbankingbackend.dtos.CustomerDTO;
import bdcc.jee.digitalbankingbackend.dtos.SavingBankAccountDTO;
import bdcc.jee.digitalbankingbackend.entities.*;
import bdcc.jee.digitalbankingbackend.enums.AccountStatus;
import bdcc.jee.digitalbankingbackend.enums.OperationType;
import bdcc.jee.digitalbankingbackend.exceptions.BalanceNotSufficientException;
import bdcc.jee.digitalbankingbackend.exceptions.BankAccountNotFoundException;
import bdcc.jee.digitalbankingbackend.exceptions.CustomerNotFoundException;
import bdcc.jee.digitalbankingbackend.repositories.AccountOperationRepository;
import bdcc.jee.digitalbankingbackend.repositories.BankAccountRepository;
import bdcc.jee.digitalbankingbackend.repositories.CustomerRepository;
import bdcc.jee.digitalbankingbackend.services.BankAccountService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

@SpringBootApplication
public class DigitalBankingBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(DigitalBankingBackendApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(BankAccountService bankAccountService) {
        return args -> {
            Stream.of("Layla","Salma","Mohamed").forEach(name -> {
                CustomerDTO customerDTO = new CustomerDTO();
                customerDTO.setName(name);
                customerDTO.setEmail(name + "@gmail.com");
                bankAccountService.saveCustomer(customerDTO);
            });
            bankAccountService.listCustomers().forEach(customer -> {
                try {
                    bankAccountService.saveCurrentBankAccount(Math.random()*900000,9000, customer.getId());
                    bankAccountService.saveSavingBankAccount(Math.random()*120000,9000, customer.getId());

                }
                catch (CustomerNotFoundException e) {
                    e.printStackTrace();
                }
            });
            List<BankAccountDTO> bankAccounts = bankAccountService.listBankAccounts();
            for (BankAccountDTO bankAccount : bankAccounts) {
                for (int i = 0; i < 10; i++) {
                    String accountId ;
                    if(bankAccount instanceof SavingBankAccountDTO) {
                        accountId = ((SavingBankAccountDTO) bankAccount).getId();
                    }
                    else {
                        accountId = ((CurrentBankAccountDTO) bankAccount).getId();
                    }
                    bankAccountService.credit(accountId,10000+Math.random()*120000,"Credit");
                    bankAccountService.debit(accountId,1000+Math.random()*90000,"Debit");
                }
            }
        };
    };

    CommandLineRunner start(CustomerRepository customerRepository,
                            BankAccountRepository bankAccountRepository,
                            AccountOperationRepository accountOperationRepository) {
        return args -> {
            Stream.of("Layla","Salma","Mohamed")
                    .forEach(name -> {
                        Customer customer = new Customer();
                        customer.setName(name);
                        customer.setEmail(name + "@gmail.com");
                        customerRepository.save(customer);
                    });
            customerRepository.findAll().forEach(customer -> {
                CurrentAccount currentAccount = new CurrentAccount();
                currentAccount.setId(UUID.randomUUID().toString());
                currentAccount.setBalance(Math.random()*90000);
                currentAccount.setCreatedAt(new Date());
                currentAccount.setStatus(AccountStatus.CREATED);
                currentAccount.setCustomer(customer);
                currentAccount.setOverDraft(9000);
                bankAccountRepository.save(currentAccount);

                SavingAccount savingAccount = new SavingAccount();
                savingAccount.setId(UUID.randomUUID().toString());
                savingAccount.setBalance(Math.random()*90000);
                savingAccount.setCreatedAt(new Date());
                savingAccount.setStatus(AccountStatus.CREATED);
                savingAccount.setCustomer(customer);
                savingAccount.setInterestRate(5.5);
                bankAccountRepository.save(savingAccount );

                bankAccountRepository.findAll().forEach(account -> {
                    for (int i = 0; i<10; i++) {
                        AccountOperation accountOperation = new AccountOperation();
                        accountOperation.setOperationDate(new Date());
                        accountOperation.setAmount(Math.random()*12000);
                        accountOperation.setType(Math.random() > 0.5 ? OperationType.DEBIT : OperationType.CREDIT);
                        accountOperation.setBankAccount(account);
                        accountOperationRepository.save(accountOperation);
                    }
                });
            });
        };
    }
}
