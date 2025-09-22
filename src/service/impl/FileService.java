package service.impl;

import java.io.*;
import java.util.ArrayList;

public class FileService {

    private static File file = new File("data.csv");
    public static long maxId = 0;

    public FileService() {
    }

    static {
        try (BufferedReader br = new BufferedReader(new FileReader(file))){
            while (true){
                String line = br.readLine();
                if (line == null) break;
                maxId++;
            }
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public void create(TransactionService transaction) {
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    System.out.println("File created");
                    try (FileWriter fw = new FileWriter(file)) {
                        BufferedWriter bw = new BufferedWriter(fw);
                        bw.write("id,date,description,amount,type");
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        try(FileWriter fw = new FileWriter(file, true)) {
            fw.write(transaction.toCSV());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void read() {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            while (true){
                String line = br.readLine();
                if(line == null){
                    break;
                }
                maxId++;
                System.out.println(line.replaceAll(",", " | "));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static ArrayList<String[]> getTransactions() {
        String line;
        ArrayList<String[]> transactions = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))){
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                transactions.add(values);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return transactions;

    }

    public static void main(String[] args) {
        System.out.println(FileService.getTransactions());
    }
}
