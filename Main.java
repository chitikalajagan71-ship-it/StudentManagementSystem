import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManagement sm = new StudentManagement();

        while(true) {

            System.out.println("\n===== Student Management System =====");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            if(choice == 1) {

                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Marks: ");
                int marks = sc.nextInt();

                Student s = new Student(id, name, marks);

                sm.addStudent(s);
            }

            else if(choice == 2) {

                sm.viewStudents();
            }

            else if(choice == 3) {

                System.out.print("Enter Student ID to Search: ");

                int id = sc.nextInt();

                sm.searchStudent(id);
            }

            else if(choice == 4) {

                System.out.print("Enter Student ID to Delete: ");

                int id = sc.nextInt();

                sm.deleteStudent(id);
            }

            else if(choice == 5) {

                System.out.println("Thank You");

                break;
            }

            else {

                System.out.println("Invalid Choice");
            }
        }
    }
}