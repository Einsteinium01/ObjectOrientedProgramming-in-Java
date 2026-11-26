public class demo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "John Doe";
        s1.age = 20;
        s1.rollno = 101;

        s1.markAttendance();
        s1.print();

        Student s2 = new Student();
        s2.name = "Jane Smith";
        s2.age = 22;
        s2.rollno = 102;

        s2.markAttendance();
        s2.print();
    }
}

class Student{
    String name;
    int age;
    int rollno;

    void markAttendance(){
        System.out.println("Attendance marked for " + name);
    }

    void print(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollno);
    }
}

