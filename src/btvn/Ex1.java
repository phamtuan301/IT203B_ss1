package btvn;
import java.util.Scanner;
public class Ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Nhap vao nam sinh:");
            String year = sc.nextLine();
            int year1 = Integer.parseInt(year);
            System.out.println("tuoi" +(2026 - year1));
        } catch (NumberFormatException e) {
            System.out.println("Nhap sai mat roi =((((");
        }finally {
            System.out.println("Don dep tai nguyen");
            sc.close();
        }
    }
}
