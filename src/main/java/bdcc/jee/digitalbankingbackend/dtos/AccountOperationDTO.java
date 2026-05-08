package bdcc.jee.digitalbankingbackend.dtos;

import bdcc.jee.digitalbankingbackend.entities.BankAccount;
import bdcc.jee.digitalbankingbackend.enums.OperationType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
public class AccountOperationDTO {
    private Long id;
    private Date operationDate;
    private double amount;
    private OperationType type;
    private String description;
}
