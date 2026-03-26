package Bank.Transactions.repository;

import Bank.Transactions.entity.Deposit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepositRepository extends JpaRepository<Deposit,Integer> {
}
