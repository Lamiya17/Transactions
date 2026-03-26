package Bank.Transactions.controller;

import Bank.Transactions.dto.CreditDTO;
import Bank.Transactions.entity.Credit;
import Bank.Transactions.service.CreditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/credit")
public class CreditController {
    @Autowired
    private CreditService creditService;
    @PostMapping
    public Credit createCredit(@Validated @RequestBody CreditDTO creditDTO){
        return creditService.createCredit(creditDTO);
    }
    @PostMapping("/pay")
    public void pay(@RequestParam int id, @RequestParam double payment){
        creditService.pay(id,payment);
    }

}
