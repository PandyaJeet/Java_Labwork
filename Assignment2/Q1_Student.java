import java.util.*;

class Student {
    String name;
    int rollNo;
    double marks;

    void display() {
        System.out.println("Name : " + name);
        System.out.println("Roll No : " + rollNo);
        System.out.println("Marks : " + marks);
    }
}

public class Q1_Student {
    public static void main(String[] args) {
        Student s1 = new Student();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter roll numbre : ");
        s1.rollNo = sc.nextInt();
        System.out.println("Enter name : ");
        s1.rollNo = sc.nextInt();
        

        s1.display();
    }
}