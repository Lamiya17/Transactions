package Bank.Transactions.dto;

import org.antlr.v4.runtime.misc.NotNull;

public class CustomerDTO {
    @NotNull
    private String name;
    @NotNull
    private String fin;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFin() {
        return fin;
    }

    public void setFin(String finKod) {
        this.fin = finKod;
    }
}
