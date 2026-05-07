package bdcc.jee.digitalbankingbackend.repositories;

import bdcc.jee.digitalbankingbackend.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
