package Bank.Transactions.controller;

import Bank.Transactions.dto.DepositDTO;
import Bank.Transactions.entity.Deposit;
import Bank.Transactions.service.DepositService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/deposit")
public class DepositController {
    @Autowired
    private DepositService depositService;
    @PostMapping
    public Deposit createDeposit(@Validated @RequestBody DepositDTO depositDTO){
        return depositService.createDeposit(depositDTO);
    }
}
