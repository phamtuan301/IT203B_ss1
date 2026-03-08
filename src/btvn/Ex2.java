package btvn;

import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so nguoi");
        int n = sc.nextInt();
        System.out.println("Nhap so nhom");
        int m = sc.nextInt();
        try {
            int result = n/m;
            System.out.println("So nguoi trong moi nhom la: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Hong chia duoc T.T");
        }finally {
            System.out.println("Don dep tai nguyen");
            sc.close();
        }
    }
}
