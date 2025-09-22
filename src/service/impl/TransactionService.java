package service.impl;

import model.Expense;
import model.Income;
import model.Transaction;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;

public class TransactionService {
    private String transaction;
    private ArrayList<String> list = new ArrayList<>();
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
        list.add(transaction.toCSV().concat("\n"));
    }

    //toCSV for the file service
    public String toCSV(){
        String csv = "";
        try {
            for (String s : list) {
                csv += s;
            }
        }catch (Exception e){
            csv = "id,date,description,amount,type\n";
        }
        return csv;
    }

    //Search using ID
    public String getByID(String id){
        for (String[] transaction : FileService.getTransactions()){
            if (transaction[0].equals(id)){
                return Arrays.toString(transaction);
            }
        }
        return null;
    }

    public ArrayList<String[]> getByDescription(String description){
        ArrayList<String[]> newList = new ArrayList<>();
        for (String[] transaction : FileService.getTransactions()){
            if (transaction[2].contains(description.trim())){
                newList.add(new String[]{Arrays.toString(transaction)});
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;

    }

    //Read All List
    public void getList(){
        FileService.read();
    }

    //Search by Date
    public ArrayList<String[]> getListByDate(LocalDate localDate){
        ArrayList<String[]> newList = new ArrayList<>();
        for(String[] transaction : FileService.getTransactions()){
            if (LocalDate.parse(transaction[1]).isEqual(localDate)){
                newList.add(new String[]{Arrays.toString(transaction)});
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;
    }

    //Search by Amount
    public ArrayList<String[]> getListByAmount(BigDecimal amount){
        ArrayList<String[]> newList = new ArrayList<>();
        for(String[] transaction : FileService.getTransactions()){
            if (new BigDecimal(transaction[3]).equals(amount)){
                newList.add(new String[]{Arrays.toString(transaction)});
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;
    }

    //Search by Type
    public ArrayList<String[]> getListByType(String transactionType){
        ArrayList<String[]> newList = new ArrayList<>();
        for(String[] transaction : FileService.getTransactions()){
            if (transaction[4].equalsIgnoreCase(transactionType)){
                newList.add(new String[]{Arrays.toString(transaction)});
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;
    }

    //Search by Amount Less Than
    public ArrayList<String[]> getAmountLessThan(BigDecimal amount){
        ArrayList<String[]> newList = new ArrayList<>();
        for(String[] transaction : FileService.getTransactions()){
            if (new BigDecimal(transaction[3]).compareTo(amount) <= 0){
                newList.add(new String[]{Arrays.toString(transaction)});
            }
        }
        if (newList.isEmpty())
            return null;
        else
            return newList;
    }

    //Search by Amount Greater Than
    public ArrayList<String[]> getAmountGreaterThan(BigDecimal amount){
        ArrayList<String[]> newList = new ArrayList<>();
        for(String[] transaction : FileService.getTransactions()){
            if (new BigDecimal(transaction[3]).compareTo(amount) >= 0){
                newList.add(new String[]{Arrays.toString(transaction)});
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
