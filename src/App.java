import model.Expense;
import model.Income;
import model.Transaction;
import service.impl.FileService;
import service.impl.TransactionService;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        TransactionService user = new TransactionService();
        FileService data = new FileService();
        mainMenu(user, data);
    }

    public static void mainMenu(TransactionService user, FileService data) {
        boolean exit = false;
        System.out.println("Welcome to Enigcash App!");
        while (!exit) {
            try{
                System.out.println("Please choose from the following options: ");
                System.out.println("1. Add Transaction \n2. Transaction History \n3. Search Transaction \n4. Balance \n5. Save Transaction \n6. Exit \n");
                Scanner sc = new Scanner(System.in);
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        addTransaction(user, data);
                        break;
                    case 2:
                        user.getList();
                        break;
                    case 3:
                        search(user);
                        break;
                    case 4:
                        System.out.println("Your Balance : Rp." + user.getBalance());
                        break;
                    case 5:
                        data.create(user);
                        break;
                    case 6:
                        System.out.println("Bye!");
                        exit = true;
                        break;

                }
            }catch (Exception e){
                System.out.println("Invalid input!");
            }
        }
    }

    public static void addTransaction(TransactionService user, FileService data) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println(lineBreaker());
            System.out.println("Please Enter the Transaction Detail!");
            System.out.println("Date (Optional) : yyyy-mm-dd");
            String dateInput = sc.nextLine();
            LocalDate date = LocalDate.now();
            try {
                date = LocalDate.parse(dateInput);
            } catch (Exception e) {
                System.out.println("Invalid date format!");
            }
            System.out.println("Description :");
            String description = sc.nextLine();
            System.out.println("Amount :");
            BigDecimal amount = sc.nextBigDecimal();
            boolean exit = false;
            Transaction.TransactionType type;
            sc.nextLine();
            while (!exit) {
                System.out.println("Type : ");
                String inputType = sc.nextLine();
                switch (inputType.toLowerCase()) {
                    case "in":
                        try {
                            user.create(new Income(date, description, amount));
                            System.out.println("Transaction successfully created!");
                        } catch (Exception e) {
                            System.err.println(e.getMessage());
                        }
                        exit = true;
                        break;
                    case "out":
                        try {
                            user.create(new Expense(date, description, amount));
                            data.create(user);
                            System.out.println("Transaction successfully created!");
                        } catch (Exception e) {
                            System.err.println(e.getMessage());
                        }
                        exit = true;
                        break;
                    default:
                        System.err.println("Invalid input!");
                }
            }
        } catch (IllegalArgumentException e){
            System.out.println("Invalid input!");
        }

    }
    public static void search(TransactionService user) {
        boolean exit = false;
        while (!exit) {
            System.out.println(lineBreaker());
            try {
                Scanner sc = new Scanner(System.in);
                System.out.println("Choose the type of transaction you want to search: ");
                System.out.println("1. Search by ID \n2. Search by Description\n3. Search by Amount\n4.Search by Type\n5. Search by Date\n6. Search by Amount Less Than\n7. Search by Amount Greater Than \n8. Exit");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.println("Please enter the ID of the transaction you want to search: ");
                        int id = sc.nextInt();
                        if (user.getByID(id) == null) {
                            System.out.println("Transaction not found!");
                        } else {
                            System.out.println("Transaction :\n" + user.getByID(id));
                        }
                        break;

                    case 2:
                        System.out.println("Please enter the description of the transaction you want to search: ");
                        sc.nextLine();
                        String description = sc.nextLine();
                        if (description.trim().isEmpty()) System.out.println("Description is empty!");
                        if (user.getByDescription(description) == null) {
                            System.out.println("Transaction not found!");
                        } else {
                            System.out.println("Transaction :\n" + user.getByDescription(description));
                        }
                        break;

                    case 3:
                        System.out.println("Please enter the amount of the transaction you want to search: ");
                        BigDecimal amount = sc.nextBigDecimal();
                        if (user.getListByAmount(amount).isEmpty()) {
                            System.out.println("Transaction not found!");
                        } else
                            System.out.println("Transaction :\n" + user.getListByAmount(amount));
                        break;

                    case 4:
                        System.out.println("Please enter the type of transaction you want to search: ");
                        sc.nextLine();
                        String type = sc.nextLine();
                        if (type.trim().isEmpty()) System.out.println("Type is empty!");
                        if (type.trim().equalsIgnoreCase("in")) {
                            if (user.getListByType(Transaction.TransactionType.IN).isEmpty())
                                System.out.println("Transaction not found!");
                            else
                                System.out.println(user.getListByType(Transaction.TransactionType.IN));
                        } else if (type.trim().equalsIgnoreCase("out")) {
                            if (user.getListByType(Transaction.TransactionType.OUT).isEmpty())
                                System.out.println("Transaction not found!");
                            else
                                System.out.println(user.getListByType(Transaction.TransactionType.OUT));
                        }
                        break;

                    case 5:
                        System.out.println("Please enter the date of transaction you want to search: ");
                        System.out.println("ex : YYYY-MM-DD");
                        sc.nextLine();
                        String dateInput = sc.nextLine();
                        LocalDate date;
                        if (dateInput.trim().isEmpty()) System.out.println("Date is empty!");
                        else {
                            try {
                                date = LocalDate.parse(dateInput);
                                if (user.getListByDate(date).isEmpty()) {
                                    System.out.println("Transaction not found!");
                                } else
                                    System.out.println(user.getListByDate(date));
                            } catch (Exception e) {
                                System.err.println("Invalid date!");
                            }
                        }
                        break;

                    case 6:
                        System.out.println("Please enter the maximum amount of the transaction you want to search: ");
                        BigDecimal maxAmount = sc.nextBigDecimal();
                        if (maxAmount.compareTo(new BigDecimal("0")) <= 0) {
                            System.out.println("Please Enter Non-Negative Amount!");
                        }
                        if (user.getAmountLessThan(maxAmount).isEmpty()) {
                            System.out.println("Transaction not found!");
                        } else {
                            System.out.println(user.getAmountLessThan(maxAmount));
                        }
                        break;

                    case 7:
                        System.out.println("Please enter the minimum amount of transaction you want to search: ");
                        BigDecimal minAmount = sc.nextBigDecimal();
                        if (minAmount.compareTo(new BigDecimal("0")) <= 0) {
                            System.out.println("Please Enter Non-Negative Amount!");
                        }
                        if (user.getAmountGreaterThan(minAmount).isEmpty()) {
                            System.out.println("Transaction not found!");
                        } else {
                            System.out.println(user.getAmountGreaterThan(minAmount));
                        }
                        break;

                    case 8:
                        exit = true;
                        break;

                    default:
                        System.err.println("Invalid input!");
                }
            } catch (IllegalArgumentException e){
                System.out.println("Invalid input!");
            }
        }
    }
    public static String lineBreaker(){
        return "===============================================================================================================";
    }
}
