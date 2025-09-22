package model;

import service.impl.TransactionService;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Income extends Transaction{

    public Income(LocalDate date, String description, BigDecimal amount) {
        super(date, description, amount, TransactionType.IN);
        super.setId(BaseEntity.getId());
    }

    public Income(String description, BigDecimal amount) {
        super(description, amount, TransactionType.IN);
        super.setId(BaseEntity.getId());
    }

    public TransactionType getType(){
        return TransactionType.IN;
    }


}
