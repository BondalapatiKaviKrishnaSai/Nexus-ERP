import java.util.*;

class Student {
    int id;
    String name;
    double gpa;

    Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }
}

public class ERP_DSA_Project {

    // ADT: ArrayList for dynamic storage (O(1) access)
    static ArrayList<Student> registry = new ArrayList<>();
    // ADT: Queue for FIFO processing
    static Queue<String> requests = new LinkedList<>();

    static void addStudent(int id, String name, double gpa) {
        registry.add(new Student(id, name, gpa));
    }

    // Linear Search: O(n) Complexity
    static Student linearSearch(int id) {
        if (registry.isEmpty()) return null;
        System.out.println("\nSearching Sequence:");
        for (int i = 0; i < registry.size(); i++) {
            Student s = registry.get(i);
            System.out.println("Step " + (i + 1) + " -> Checking ID: " + s.id);
            if (s.id == id) {
                System.out.println("Match Found!");
                return s;
            }
        }
        return null;
    }
    

    // Bubble Sort: O(n^2) Complexity
    static void bubbleSort() {
        int n = registry.size();
        if (n < 2) return;
        System.out.println("\nSorting Students by GPA (Descending):");
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (registry.get(j).gpa < registry.get(j + 1).gpa) {
                    Student temp = registry.get(j);
                    registry.set(j, registry.get(j + 1));
                    registry.set(j + 1, temp);
                }
            }
        }
    }
    

    static void displayStudents() {
        if (registry.isEmpty()) {
            System.out.println("Registry is empty.");
            return;
        }
        System.out.println("\n--- Current Student List ---");
        for (Student s : registry) {
            System.out.println("ID: " + s.id + " | Name: " + s.name + " | GPA: " + s.gpa);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number of students to initialize: ");
            int n = sc.nextInt();

            for (int i = 0; i < n; i++) {
                System.out.println("\n--- Entry " + (i + 1) + " ---");
                System.out.print("Student ID: ");
                int id = sc.nextInt();
                sc.nextLine(); // Fix: Clear buffer after nextInt()
                
                System.out.print("Name: ");
                String name = sc.nextLine();
                
                System.out.print("GPA: ");
                double gpa = sc.nextDouble();
                addStudent(id, name, gpa);
            }

            displayStudents();

            System.out.print("\nEnter ID to search: ");
            int searchId = sc.nextInt();
            Student result = linearSearch(searchId);
            if (result != null) {
                System.out.println("Result: " + result.name + " found with GPA " + result.gpa);
            } else {
                System.out.println("Student with ID " + searchId + " not found.");
            }

            bubbleSort();
            System.out.println("\n--- Sorted Registry (By Merit) ---");
            displayStudents();

            sc.nextLine(); // Clear buffer
            System.out.print("\nEnter a Student Request (e.g., Leave, Retake): ");
            String req = sc.nextLine();
            requests.add(req);
            
            System.out.println("\n--- Processing Queue ---");
            if (!requests.isEmpty()) {
                System.out.println("System Processing: " + requests.poll());
            }

        } catch (Exception e) {
            System.out.println("Error: Invalid input format.");
        } finally {
            sc.close();
        }
    }
}