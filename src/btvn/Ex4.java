package btvn;

import java.io.IOException;

public class Ex4 {
    public static void processUserData() throws IOException {
        System.out.println("Dang xu ly B");
        saveToFile();
    }
    public static void saveToFile() throws IOException {
        System.out.println("Dang luu file");
        throw new IOException("Loi luu file");
    }

    public static void main(String[] args) {
        try {
            processUserData();
        }catch (IOException e) {
            System.out.println("Loi");
        }finally {
            System.out.println("Chuong trinh dang chay");
        }
    }
}
