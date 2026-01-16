import java.util.*;

public class StudentGradeManagement {

    public static void main(String[] args) {

        HashMap<String, Integer> students = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Student Grade Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Sort by Grade");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();

                System.out.print("Enter grade: ");
                int grade = sc.nextInt();

                students.put(name, grade);
                System.out.println("Student added.");

            } else if (choice == 2) {
                System.out.println("\nStudent List:");
                for (String name : students.keySet()) {
                    System.out.println(name + " : " + students.get(name));
                }

            } else if (choice == 3) {
                List<Map.Entry<String, Integer>> list =
                        new ArrayList<>(students.entrySet());

                list.sort(Map.Entry.comparingByValue());

                System.out.println("\nSorted Students:");
                for (Map.Entry<String, Integer> entry : list) {
                    System.out.println(entry.getKey() + " : " + entry.getValue());
                }

            } else if (choice == 4) {
                System.out.println("Program ended.");
                break;

            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
