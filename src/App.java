import model.Expense;
import model.Income;
import model.Transaction;
import service.impl.FileService;
import service.impl.TransactionService;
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
                e.printStackTrace();
            }
        }
    }

    public static void addTransaction(TransactionService user, FileService data) {
        try {
            LocalDate date;
            Scanner sc = new Scanner(System.in);
            System.out.println(lineBreaker());
            System.out.println("Please Enter the Transaction Detail!");
            while(true) {
                System.out.println("Date (Optional) : yyyy-mm-dd");
                String dateInput = sc.nextLine();
                if (dateInput.isEmpty()) {
                    date = LocalDate.now();
                } else {
                    try {
                        date = LocalDate.parse(dateInput);
                        break;
                    } catch (Exception e) {
                        System.err.println("Invalid date!");
                    }
                }
            }
            System.out.println("Description :");
            String description = sc.nextLine();
            System.out.println("Amount :");
            BigDecimal amount = sc.nextBigDecimal();
            boolean exit = false;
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
            e.printStackTrace();
        }

    }
    public static void search(TransactionService user) {
        boolean exit = false;
        while (!exit) {
            System.out.println(lineBreaker());
            try {
                Scanner sc = new Scanner(System.in);
                System.out.println("Choose the type of transaction you want to search: ");
                System.out.println("1. Search by ID \n2. Search by Description\n3. Search by Amount\n4. Search by Type\n5. Search by Date\n6. Exit");
                System.out.println("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.println("Please enter the ID of the transaction you want to search: ");
                        String id = sc.nextLine();
                        if (user.getByID(id) == null) {
                            System.out.println("Transaction not found!");
                        } else {
                            System.out.println("Transaction :\n" + user.getByID(id));
                        }
                        break;

                    case 2:
                        System.out.println("Please enter the description of the transaction you want to search: ");
                        String description = sc.nextLine();
                        if (description.trim().isEmpty()) System.out.println("Description is empty!");
                        if (user.getByDescription(description) == null) {
                            System.out.println("Transaction not found!");
                        } else {
                            System.out.println("Transaction :\n");
                            user.getByDescription(description).forEach(System.out::println);
                        }
                        break;

                    case 3:
                        System.out.println("Please enter the amount of the transaction you want to search: ");
                        String amount = sc.nextLine();
                        if (user.getListByAmount(amount).isEmpty()) {
                            System.out.println("Transaction not found!");
                        } else
                            System.out.println("Transaction :\n" + user.getListByAmount(amount));
                        break;

                    case 4:
                        System.out.println("Please enter the type of transaction you want to search: ");
                        String type = sc.nextLine();
                        if (type.trim().isEmpty()) System.out.println("Type is empty!");
                        if (type.trim().equalsIgnoreCase("in")) {
                            if (user.getListByType(Transaction.TransactionType.IN) == null)
                                System.out.println("Transaction not found!");
                            else
                                System.out.println(user.getListByType(Transaction.TransactionType.IN));
                        } else if (type.trim().equalsIgnoreCase("out")) {
                            if (user.getListByType(Transaction.TransactionType.OUT) == null)
                                System.out.println("Transaction not found!");
                            else
                                System.out.println(user.getListByType(Transaction.TransactionType.OUT));
                        }
                        break;

                    case 5:
                        System.out.println("Please enter the date of transaction you want to search: ");
                        System.out.print("Enter Year : ");
                        int yearInput = sc.nextInt();
                        System.out.print("Enter Month : ");
                        int monthInput = sc.nextInt();
                        System.out.print("Enter Day : ");
                        int dayInput = sc.nextInt();
                            try {
                                LocalDate date = LocalDate.of(yearInput, monthInput, dayInput);
                                if (user.getListByDate(date).isEmpty()) {
                                    System.out.println("Transaction not found!");
                                } else
                                    System.out.println(user.getListByDate(date));
                            } catch (Exception e) {
                                e.printStackTrace();
                                System.err.println("Invalid date!");
                            }
                        break;

                    case 6:
                        exit = true;
                        break;

                    default:
                        System.err.println("Invalid input!");
                }
            } catch (IllegalArgumentException e){
                e.printStackTrace();
            }
        }
    }
    public static String lineBreaker(){
        return "===============================================================================================================";
    }
}
