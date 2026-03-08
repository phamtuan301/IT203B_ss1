package btvn;

public class Ex3 {
    public static void main(String[] args) {
        try {
            User user = new User(20);
            System.out.println(user.getAge());
            User user1 = new User(-20);
        } catch (IllegalArgumentException | InvalidAgeException e) {
            System.out.println("Tuoi khong the am");
        }finally {
            System.out.println("Don dep tai nguyen");
        }
    }
}
