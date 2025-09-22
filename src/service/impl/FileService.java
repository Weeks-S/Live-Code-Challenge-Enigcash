package service.impl;

import model.Transaction;

import java.io.*;

public class FileService {
    File file = new File("data.csv");
    public static long maxId = 0;

    public FileService() {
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
        try(BufferedReader br = new BufferedReader(new FileReader("data.csv"))) {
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
}
