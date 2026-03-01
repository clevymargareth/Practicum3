public class Dosen06 {
    String code;
    String name;
    boolean gender; 
    int age;

    Dosen06(String code, String name, boolean gender, int age) {
        this.code = code;
        this.name = name;
        this.gender = gender;
        this.age = age;
    }

    void printInfo() {
        System.out.println("Code   : " + code);
        System.out.println("Name   : " + name);
        System.out.println("Gender : " + (gender ? "Male" : "Female"));
        System.out.println("Age    : " + age);
        System.out.println("----------------------");
    }
}