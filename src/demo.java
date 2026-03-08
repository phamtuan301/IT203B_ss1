import exception.checkedexception;
import exception.uncheckedexception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class demo {
    public static void main(String[] args) {
        String abc = null;
//        abc.length();
        checkedexception obj = new checkedexception("Checked Exception");
        obj.setError("Checked Exception");
        System.out.println(obj.getError());

        uncheckedexception obj2 = new uncheckedexception("Unchecked Exception");
        obj2.setError("Unchecked Exception");
        System.out.println(obj2.getError());
        Exception a = new Exception();
        try {
            int n = inputInt();
        } catch (checkedexception e) {

        }
    }
    public static int inputInt() throws checkedexception{
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                // khoi code sinh ra loi
                System.out.println("Enter a number: ");
                int num = sc.nextInt();

                if(num < 0) {
                    System.out.println("Nhap sai roi");
                    continue;
                }
                return num;
            } catch (InputMismatchException e) {
                // xu ly loi
//                System.out.println("Nhap sai roi");
                throw new checkedexception("hehe");
            } finally {
                // chay ma khong quan tam try catch
                System.out.println("Chay ma khong quan tam try catch");

            }
        }
    }
}
