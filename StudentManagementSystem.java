import java.util.Scanner;

public class StudentManagementSystem {

    // just using arrays, simple and straightforward
    static int[] ids = new int[100];
    static String[] names = new String[100];
    static int[] ages = new int[100];
    static String[] courses = new String[100];
    static double[] marks = new double[100];
    static int count = 0;
    static int idCounter = 1;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // add some default students so we have data to play with
        addStudent("Aarav Kumar", 19, "Computer Science", 88.5);
        addStudent("Priya Sharma", 20, "Electronics", 76.0);
        addStudent("Ravi Reddy", 21, "Mechanical", 55.0);
        addStudent("Sneha Iyer", 18, "Computer Science", 95.0);
        addStudent("Mohammed Ali", 22, "Civil Engg", 63.5);

        int choice;

        do {
            System.out.println("\n=============================");
            System.out.println("  Student Management System");
            System.out.println("=============================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Show Statistics");
            System.out.println("0. Exit");
            System.out.println("=============================");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (choice == 1) {
                addStudentMenu();
            } else if (choice == 2) {
                viewAllStudents();
            } else if (choice == 3) {
                searchStudent();
            } else if (choice == 4) {
                updateStudent();
            } else if (choice == 5) {
                deleteStudent();
            } else if (choice == 6) {
                showStats();
            } else if (choice == 0) {
                System.out.println("Bye bye!");
            } else {
                System.out.println("Wrong choice, try again.");
            }

        } while (choice != 0);
    }

    // ---- add student from menu ----
    static void addStudentMenu() {
        System.out.println("\n-- Add New Student --");
        System.out.print("Name   : ");
        String name = sc.nextLine();
        System.out.print("Age    : ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Course : ");
        String course = sc.nextLine();
        System.out.print("Marks  : ");
        double mark = sc.nextDouble();
        sc.nextLine();

        addStudent(name, age, course, mark);
        System.out.println("Student added!");
    }

    // ---- actual add logic ----
    static void addStudent(String name, int age, String course, double mark) {
        ids[count]     = idCounter++;
        names[count]   = name;
        ages[count]    = age;
        courses[count] = course;
        marks[count]   = mark;
        count++;
    }

    // ---- show all students in a table ----
    static void viewAllStudents() {
        if (count == 0) {
            System.out.println("No students yet.");
            return;
        }

        System.out.println("\n-- All Students --");
        System.out.printf("%-5s %-20s %-5s %-20s %-8s %-6s%n",
                "ID", "Name", "Age", "Course", "Marks", "Grade");
        System.out.println("-----------------------------------------------------------------");

        for (int i = 0; i < count; i++) {
            System.out.printf("%-5d %-20s %-5d %-20s %-8.2f %-6s%n",
                    ids[i], names[i], ages[i], courses[i], marks[i], getGrade(marks[i]));
        }

        System.out.println("-----------------------------------------------------------------");
        System.out.println("Total: " + count + " students");
    }

    // ---- search by name ----
    static void searchStudent() {
        System.out.print("\nEnter name to search: ");
        String keyword = sc.nextLine().toLowerCase();

        boolean found = false;
        System.out.printf("%-5s %-20s %-5s %-20s %-8s %-6s%n",
                "ID", "Name", "Age", "Course", "Marks", "Grade");
        System.out.println("-----------------------------------------------------------------");

        for (int i = 0; i < count; i++) {
            if (names[i].toLowerCase().contains(keyword)) {
                System.out.printf("%-5d %-20s %-5d %-20s %-8.2f %-6s%n",
                        ids[i], names[i], ages[i], courses[i], marks[i], getGrade(marks[i]));
                found = true;
            }
        }

        if (!found) {
            System.out.println("No student found with that name.");
        }
    }

    // ---- update student ----
    static void updateStudent() {
        viewAllStudents();
        System.out.print("\nEnter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        int index = findIndex(id);
        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Current Name   : " + names[index]);
        System.out.print("New Name       : ");
        names[index] = sc.nextLine();

        System.out.println("Current Age    : " + ages[index]);
        System.out.print("New Age        : ");
        ages[index] = sc.nextInt();
        sc.nextLine();

        System.out.println("Current Course : " + courses[index]);
        System.out.print("New Course     : ");
        courses[index] = sc.nextLine();

        System.out.println("Current Marks  : " + marks[index]);
        System.out.print("New Marks      : ");
        marks[index] = sc.nextDouble();
        sc.nextLine();

        System.out.println("Updated successfully!");
    }

    // ---- delete student ----
    static void deleteStudent() {
        viewAllStudents();
        System.out.print("\nEnter Student ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        int index = findIndex(id);
        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Are you sure you want to delete " + names[index] + "? (y/n): ");
        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("y")) {
            // shift everything left to fill the gap
            for (int i = index; i < count - 1; i++) {
                ids[i]     = ids[i + 1];
                names[i]   = names[i + 1];
                ages[i]    = ages[i + 1];
                courses[i] = courses[i + 1];
                marks[i]   = marks[i + 1];
            }
            count--;
            System.out.println("Student deleted.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    // ---- simple stats ----
    static void showStats() {
        if (count == 0) {
            System.out.println("No students to analyse.");
            return;
        }

        double total   = 0;
        double highest = marks[0];
        double lowest  = marks[0];
        String topName = names[0];
        String lowName = names[0];

        for (int i = 0; i < count; i++) {
            total += marks[i];
            if (marks[i] > highest) {
                highest = marks[i];
                topName = names[i];
            }
            if (marks[i] < lowest) {
                lowest  = marks[i];
                lowName = names[i];
            }
        }

        System.out.println("\n-- Class Statistics --");
        System.out.println("Total Students : " + count);
        System.out.printf ("Average Marks  : %.2f%n", total / count);
        System.out.printf ("Highest Marks  : %.2f  (%s)%n", highest, topName);
        System.out.printf ("Lowest  Marks  : %.2f  (%s)%n", lowest,  lowName);
    }

    // ---- find array index from student ID ----
    static int findIndex(int id) {
        for (int i = 0; i < count; i++) {
            if (ids[i] == id) return i;
        }
        return -1; // not found
    }

    // ---- grade based on marks ----
    static String getGrade(double m) {
        if (m >= 90) return "A+";
        else if (m >= 80) return "A";
        else if (m >= 70) return "B";
        else if (m >= 60) return "C";
        else if (m >= 50) return "D";
        else              return "F";
    }
}
