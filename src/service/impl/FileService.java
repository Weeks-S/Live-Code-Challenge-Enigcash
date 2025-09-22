package service.impl;

import model.Transaction;

import java.io.*;

public class FileService {
    Transaction transaction;
    File file = new File("data.csv");

    public FileService(TransactionService transaction) {
        this.create(transaction);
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

    public void read(TransactionService transaction) {
        try(BufferedReader br = new BufferedReader(new FileReader(file))) {
            while (true){
                String line = br.readLine();
                if(line == null){
                    break;
                }
                System.out.println(line);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
