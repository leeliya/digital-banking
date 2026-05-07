package bdcc.jee.digitalbankingbackend.repositories;

import bdcc.jee.digitalbankingbackend.entities.AccountOperation;
import bdcc.jee.digitalbankingbackend.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountOperationRepository extends JpaRepository<AccountOperation, Long> {
}
