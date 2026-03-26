package Bank.Transactions.service;

import Bank.Transactions.dto.DepositDTO;
import Bank.Transactions.entity.Deposit;
import Bank.Transactions.repository.DepositRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepositService {
    @Autowired
    private DepositRepository depositRepository;

    public Deposit createDeposit(DepositDTO depositDTO) {
        Deposit deposit = new Deposit();
        deposit.setCustomerId(depositDTO.getCustomerId());
        deposit.setAmount(depositDTO.getAmount());
        deposit.setInterest(17);
        return depositRepository.save(deposit);
    }

}
