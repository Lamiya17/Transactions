package Bank.Transactions.dto;

import org.antlr.v4.runtime.misc.NotNull;

public class DepositDTO {
    @NotNull
    private int customerId;
    @NotNull
    private double amount;

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
}
