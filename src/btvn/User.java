package btvn;

public class User {
    private int age;
    public User(int age) throws InvalidAgeException {
        setAge(age);
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) throws InvalidAgeException {
        if(age < 0){
            throw new InvalidAgeException("Tuoi khong the am");
        }
        this.age = age;
    }
}
