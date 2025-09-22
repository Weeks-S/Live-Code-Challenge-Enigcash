package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Expense  extends Transaction{

    public Expense(LocalDate date, String description, BigDecimal amount) {
        super(date, description, amount, TransactionType.OUT);
        super.setId(BaseEntity.getId());
    }

    public Expense(String description, BigDecimal amount) {
        super(description, amount, TransactionType.OUT);
        super.setId(BaseEntity.getId());
    }

    public TransactionType getType(){
        return TransactionType.OUT;
    }

}
