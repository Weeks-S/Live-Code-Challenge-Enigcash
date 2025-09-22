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
    private BigDecimal balance = new BigDecimal(0);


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
        try{
            return this.transaction.toCSV();
        }catch (Exception e){
            return "id,date,description,amount,type\n";
        }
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

    public ArrayList<String> getByDescription(String description){
        ArrayList<String> newList = new ArrayList<>();
        for (Transaction transaction : list){
            if (transaction.getDescription().toLowerCase().contains(description.toLowerCase())){
                newList.add(transaction.toString());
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
            System.out.println("ID: " + transaction.getId() + " | Description: " + transaction.getDescription() + " | Date: " + transaction.getDate() + " | Amount: " + transaction.getAmount() + " | Type: " + transaction.getType() + " | Created At: " + BaseEntity.getTime());
        }
    }

    //Search by Date
    public ArrayList<String> getListByDate(LocalDate localDate){
        ArrayList<String> newList = new ArrayList<>();
        for(Transaction transaction : list){
            if (transaction.getDate().isEqual(localDate)){
                newList.add(transaction.toString());
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;
    }

    //Search by Amount
    public ArrayList<String> getListByAmount(BigDecimal amount){
        ArrayList<String> newList = new ArrayList<>();
        for(Transaction transaction : list){
            if (transaction.getAmount().compareTo(amount) == 0){
                newList.add(transaction.toString());
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;
    }

    //Search by Type
    public ArrayList<String> getListByType(Transaction.TransactionType transactionType){
        ArrayList<String> newList = new ArrayList<>();
        for(Transaction transaction : list){
            if (transaction.getType() == transactionType){
                newList.add(transaction.toString());
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;
    }

    //Search by Amount Less Than
    public ArrayList<String> getAmountLessThan(BigDecimal amount){
        ArrayList<String> newList = new ArrayList<>();
        for(Transaction transaction : list){
            if (transaction.getAmount().compareTo(amount) <= 0){
                newList.add(transaction.toString());
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;
    }

    //Search by Amount Greater Than
    public ArrayList<String> getAmountGreaterThan(BigDecimal amount){
        ArrayList<String> newList = new ArrayList<>();
        for(Transaction transaction : list){
            if (transaction.getAmount().compareTo(amount) >= 0){
                newList.add(transaction.toString());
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
