import exception.uncheckedexception;

import java.util.Scanner;

public class demo1 {
    public static void main(String[] args) {
        inputInt();


    }
    static Scanner sc = new Scanner(System.in);
    public static int inputInt() {
        while (true) {
            try {
                System.out.println("Enter a number: ");
                int num = sc.nextInt();
                return num;
            } catch (NumberFormatException e) {
                System.out.println("Nhap sai roi");
                sc.next();
            }
        }
    }
    public static byte inputByte() {
        while (true) {
            try {
                System.out.println("Enter a byte: ");
                byte byte1 = sc.nextByte();
                return byte1;
            } catch (NumberFormatException e) {
                System.out.println("Nhap sai roi");
                sc.nextLine();
            }
        }
    }
    public static short inputShort() {
        while (true) {
            try {
                System.out.println("Enter a short: ");
                short short1 = sc.nextShort();
                return short1;
            } catch (NumberFormatException e) {
                System.out.println("Nhap sai roi");
                sc.nextLine();
            }
        }
    }
    public static long inputLong() {
        while (true) {
            try {
                System.out.println("Enter a long: ");
                long long1 = sc.nextLong();
                return long1;
            } catch (NumberFormatException e) {
                System.out.println("Nhap sai roi");
                sc.nextLine();
            }
        }
    }
    public static float inputFloat() {
        while (true) {
            try {
                System.out.println("Enter a float: ");
                float float1 = sc.nextFloat();
                return float1;
            } catch (NumberFormatException e) {
                System.out.println("Nhap sai roi");
                sc.nextLine();
            }
        }
    }
    public static double inputDouble() {
        while (true) {
            try {
                System.out.println("Enter a double: ");
                double double1 = sc.nextDouble();
                return double1;
            } catch (NumberFormatException e) {
                System.out.println("Nhap sai roi");
                sc.nextLine();
            }
        }
    }
    public static char inputChar() {
        while (true) {
            try {
                System.out.println("Enter a char: ");
                char char1 = sc.next().charAt(0);
                return char1;
            } catch (Exception e) {
                System.out.println("Nhap sai roi");
                sc.nextLine();
            }
        }
    }
    public static String inputString() {
        while (true) {
            try {
                System.out.println("Enter a string: ");
                String str = sc.nextLine();
                return str;
            } catch (Exception e) {
                System.out.println("Nhap sai roi");
            }
        }
    }
    public static boolean inputBoolean() {
        while (true) {
            try {
                System.out.println("Enter a boolean: ");
                boolean bool = sc.nextBoolean();
                return bool;
            } catch (Exception e) {
                System.out.println("Nhap sai roi");
                sc.nextLine();
            }
        }
    }
}
