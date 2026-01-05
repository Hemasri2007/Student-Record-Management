import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    int age;
    double marks;

    Student(int id, String name, int age, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
    }
}

public class StudentManagement {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- STUDENT RECORD MANAGEMENT ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    list.add(new Student(id, name, age, marks));
                    System.out.println("Student Added Successfully");
                    break;

                case 2:
                    System.out.println("\nID  Name  Age  Marks");
                    for (Student s : list) {
                        System.out.println(s.id + "  " + s.name + "  " + s.age + "  " + s.marks);
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to Search: ");
                    int searchId = sc.nextInt();
                    boolean found = false;

                    for (Student s : list) {
                        if (s.id == searchId) {
                            System.out.println("Record Found:");
                            System.out.println(s.id + " " + s.name + " " + s.age + " " + s.marks);
                            found = true;
                        }
                    }
                    if (!found)
                        System.out.println("Student Not Found");
                    break;

                case 4:
                    System.out.print("Enter ID to Update: ");
                    int updateId = sc.nextInt();

                    for (Student s : list) {
                        if (s.id == updateId) {
                            sc.nextLine();
                            System.out.print("Enter New Name: ");
                            s.name = sc.nextLine();
                            System.out.print("Enter New Age: ");
                            s.age = sc.nextInt();
                            System.out.print("Enter New Marks: ");
                            s.marks = sc.nextDouble();
                            System.out.println("Record Updated");
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter ID to Delete: ");
                    int deleteId = sc.nextInt();

                    for (int i = 0; i < list.size(); i++) {
                        if (list.get(i).id == deleteId) {
                            list.remove(i);
                            System.out.println("Student Deleted");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);
    }
}