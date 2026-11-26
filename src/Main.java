import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static final int students = 5;
    static final int subjects = 3;
    static final int PASS_MARK = 50;
    static final String[] subjectNames = {"Math", "Science", "English"};

    static Scanner scanner = new Scanner(System.in);

    static void readStudents(String[] names, int[][] grades) {
        for (int i = 0; i < students; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            names[i] = scanner.nextLine().trim();

            for (int j = 0; j < subjects; j++) {
                grades[i][j] = readGrade(names[i], subjectNames[j]);
            }
            System.out.println();
        }
    }

    static int readGrade(String student, String subject) {
        while (true) {
            System.out.print("  Enter " + subject + " grade for " + student + " (0-100): ");
            if (scanner.hasNextInt()) {
                int grade = scanner.nextInt();
                scanner.nextLine(); // clear the rest of the line
                if (grade >= 0 && grade <= 100) {
                    return grade;
                }
            } else {
                scanner.nextLine(); // discard non-number input
            }
            System.out.println("Invalid grade.");
        }
    }

    static void showNames(String[] names) {
        System.out.println("\n--- Students ---");
        for (int i = 0; i < names.length; i++) {
            System.out.println((i + 1) + ". " + names[i]);
        }
    }

    static void mainMenu(){
        System.out.println("\n===== Main Menu =====");
        System.out.println("1. Show All Students names.");
        System.out.println("2. Show all Students grades in each subject.");
        System.out.println("3. Search Student by name.");
        System.out.println("4. Count Passed Students");
        System.out.println("5. Exit");
    }

    static int readMenuChoice() {
        System.out.print("Choose an option: ");
        if (scanner.hasNextInt()) {
            int choice = scanner.nextInt();
            scanner.nextLine();
            return choice;
        }
        scanner.nextLine();
        return -1;
    }

   static void showAllGrades(String[] names, int[][] grades) {
        System.out.println("\n--- Grades ---");
        System.out.printf("%-15s", "Name");
        for (String subject : subjectNames) {
            System.out.printf("%-12s", subject);
        }
        System.out.println();

        for (int i = 0; i < students; i++) {
            System.out.printf("%-15s", names[i]);
            for (int j = 0; j < subjects; j++) {
                System.out.printf("%-12s", grades[i][j] + " (" + letterGrade(grades[i][j]) + ")");
            }
            System.out.println();
        }
       System.out.println();
       for (int j = 0; j < subjects; j++) {
           int sum = 0;
           int highest = grades[0][j];
           for (int i = 0; i < students; i++) {
               sum += grades[i][j];
               if (grades[i][j] > highest) {
                   highest = grades[i][j];
               }
           }
           double average = (double) sum / students;
           System.out.printf("%-8s -> Average: %.2f | Highest: %d%n",
                   subjectNames[j], average, highest);
       }
   }

    static void searchStudent(String[] names, int[][] grades) {
        System.out.print("Enter student name to search: ");
        String target = scanner.nextLine().trim();

        for (int i = 0; i < students; i++) {
            if (names[i].equalsIgnoreCase(target)) {
                System.out.println("\nStudent found: " + names[i]);
                for (int j = 0; j < subjects; j++) {
                    System.out.println("  " + subjectNames[j] + ": " + grades[i][j]
                            + " (" + letterGrade(grades[i][j]) + ")");
                }
                return;
            }
        }
        System.out.println("Student not found.");
    }

    static char letterGrade(int grade) {
        if (grade >= 85) return 'A';
        if (grade >= 75) return 'B';
        if (grade >= 65) return 'C';
        if (grade >= 50) return 'D';
        return 'F';
    }

    static void countPassed(String[] names, int[][] grades) {
        int passed = 0;
        for (int i = 0; i < students; i++) {
            int sum = 0;
            for (int j = 0; j < subjects; j++) {
                sum += grades[i][j];
            }
            if ((double) sum / subjects >= PASS_MARK) {
                passed++;
            }
        }
        System.out.println("\nPassed students: " + passed + " out of " + students);
    }



    public static void main(String[] args) {
        String[] names = new String[students];
        int[][] grades = new int[students][subjects];

        readStudents(names, grades);

        int choice;
        do {
            mainMenu();
            choice = readMenuChoice();

            switch (choice){
                case 1:
                    showNames(names);
                    break;
                case 2:
                    showAllGrades(names, grades);
                    break;
                case 3:
                    searchStudent(names, grades);
                    break;
                case 4:
                    countPassed(names, grades);
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose from the menu.");

            }

        } while (choice != 5);

    }
}
