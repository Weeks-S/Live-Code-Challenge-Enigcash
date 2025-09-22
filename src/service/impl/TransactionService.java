package service.impl;

import model.BaseEntity;
import model.Transaction;
import service.CsvPersistable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

public class TransactionService implements CsvPersistable {
    private Transaction transaction;
    private ArrayList<Transaction> list = new ArrayList<>();
    private BigDecimal balance;


    public TransactionService() {
    }

    public void create(Transaction transaction){
        //Validation For Desc
        if (transaction.getDescription() == null || transaction.getDescription().isEmpty() || transaction.getDescription().length() > 255){
            throw new IllegalArgumentException("Description must be between 1 and 255 characters!");
        } else transaction.setDescription(transaction.getDescription().trim());

        //Set the date
        transaction.setDate(transaction.getDate());

        //Validation for Amount
        if(transaction.getAmount().compareTo(new BigDecimal(0)) <= 0){
            throw new IllegalArgumentException("Amount must be greater than zero!");
        } else transaction.setAmount(transaction.getAmount());

        this.setBalance(transaction.getType() == Transaction.TransactionType.IN ? balance.add(transaction.getAmount()) : balance.subtract(transaction.getAmount()));

        //Add the transaction to the list
        this.transaction = transaction;
        list.add(transaction);
    }

    //toCSV for the file service
    public String toCSV(){
        return this.transaction.toCSV();
    }

    //Search using ID
    public Transaction getByID(int id){
        for (Transaction transaction : list){
            if (transaction.getId() == id){
                return transaction;
            }
        }
        return null;
    }

    public ArrayList<Transaction> getByDescription(String description){
        ArrayList<Transaction> newList = new ArrayList<>();
        for (Transaction transaction : list){
            if (transaction.getDescription().toLowerCase().contains(description.toLowerCase())){
                newList.add(transaction);
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;

    }

    //Read All List
    public void getList(){
        for(Transaction transaction : list){
            System.out.println("ID: " + transaction.getId() + " | Description: " + transaction.getDescription() + " | Date: " + transaction.getDate() + " | Amount: " + transaction.getAmount() + " | Type: " + transaction.getType() + "| Created At: " + BaseEntity.getTime());
        }
    }

    //Search by Date
    public ArrayList<Transaction> getListByDate(LocalDate localDate){
        ArrayList<Transaction> newList = new ArrayList<>();
        for(Transaction transaction : list){
            if (transaction.getDate().isEqual(localDate)){
                newList.add(transaction);
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;
    }

    //Search by Amount
    public ArrayList<Transaction> getListByAmount(BigDecimal amount){
        ArrayList<Transaction> newList = new ArrayList<>();
        for(Transaction transaction : list){
            if (transaction.getAmount().compareTo(amount) == 0){
                newList.add(transaction);
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;
    }

    //Search by Type
    public ArrayList<Transaction> getListByType(Transaction.TransactionType transactionType){
        ArrayList<Transaction> newList = new ArrayList<>();
        for(Transaction transaction : list){
            if (transaction.getType() == transactionType){
                newList.add(transaction);
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;
    }

    //Search by Amount Less Than
    public ArrayList<Transaction> getAmountLessThan(BigDecimal amount){
        ArrayList<Transaction> newList = new ArrayList<>();
        for(Transaction transaction : list){
            if (transaction.getAmount().compareTo(amount) <= 0){
                newList.add(transaction);
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;
    }

    //Search by Amount Greater Than
    public ArrayList<Transaction> getAmountGreaterThan(BigDecimal amount){
        ArrayList<Transaction> newList = new ArrayList<>();
        for(Transaction transaction : list){
            if (transaction.getAmount().compareTo(amount) >= 0){
                newList.add(transaction);
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
