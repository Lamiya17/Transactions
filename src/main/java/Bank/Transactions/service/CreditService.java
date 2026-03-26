package Bank.Transactions.service;

import Bank.Transactions.dto.CreditDTO;
import Bank.Transactions.entity.Credit;
import Bank.Transactions.repository.CreditRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreditService {
    @Autowired
    private CreditRepository creditRepository;
    public Credit createCredit(CreditDTO creditDTO) {
        Credit credit = new Credit();
        credit.setCustomerId(creditDTO.getCustomerId());
        credit.setAmount(creditDTO.getAmount());
        credit.setInterestrate(10);
        credit.setRemainingAmount(credit.getAmount());
        return creditRepository.save(credit);
    }
    public void pay(int id, double payment){
        Credit credit = creditRepository.findById(id).orElseThrow();
        credit.setRemainingAmount(credit.getRemainingAmount()-payment);
            creditRepository.save(credit);
    }
}
