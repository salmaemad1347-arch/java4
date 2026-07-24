import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.print("Enter the number of students: ");
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        student[] students = new student[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter student's information " + (i + 1) + ":");
            ///////////////////////////////////
            System.out.print("Enter ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter grade: ");
            double grade = scanner.nextDouble();
                if (grade < 0 || grade > 100) {
                    System.out.println(" Grade must be between 0 and 100. Try again.");

            double g;
                g = scanner.nextDouble();
            grade= g;}
            students[i] = new student(id, name, grade);
            scanner.nextLine();
    }  ///////////////////////////////////////////////////////////////////////////
        int choice;
        do {
            System.out.println("--- Main Menu ---");
            System.out.println("1. Display Students");
            System.out.println("2. Calculate Average Grade");
            System.out.println("3. Find Highest Grade");
            System.out.println("4. Search Student by ID");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                  for (int i = 0; i < students.length; i++) {
                   students[i].introduce();
                    }
                    break;
                case 2:
                    double sum = 0;
                    for (int i = 0; i < students.length; i++) {
                        sum += students[i].showGrade();
                    }
                    double average = sum / students.length;
                    System.out.println("Average Grade: " + average);
                    break;
                case 3:
                    double highestGrade ;
                    for (int i = 0; i < students.length; i++) {
                        highestGrade=students[0].showGrade() ;
                                if(students[i].showGrade() >students[0].showGrade()) {
                                    highestGrade = students[i].showGrade();
                                    System.out.println("Highest Grade=" + highestGrade);
                                }}
                    break;
                    case 4 :
                        boolean found=false ;
                        System.out.print("Enter ID to search: ");
                        int searchId = scanner.nextInt();
                        for (int i = 0; i < students.length; i++) {
                            if (searchId == students[i].showId()) {
                                System.out.println("Student Found");
                                students[i].introduce();
                                found=true ;
                                break;
                            }
                             else
                                 found=false ;
                                System.out.println("Student NOT Found.Try again");
                        }
                        break;
                case 0:
                    System.out.println("Thank you");
                    break;
                default:
                System.out.println("Invalid choice! Please choose a valid option.");
        }
    } while (choice != 0);
}}
