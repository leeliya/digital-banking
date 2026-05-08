package bdcc.jee.digitalbankingbackend.dtos;

import bdcc.jee.digitalbankingbackend.entities.Customer;
import bdcc.jee.digitalbankingbackend.enums.AccountStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.util.Date;

@Data
public class SavingBankAccountDTO extends BankAccountDTO {
    private String id;
    private double balance;
    private Date createdAt;
    private AccountStatus status;
    private CustomerDTO customerDTO;
    protected double interestRate;
}
