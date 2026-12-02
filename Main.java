import java.util.Scanner;

class Student {
    int id;
    String name;
    double cgpa;
    String company = "Not Placed";

    Student(int id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println(id + " | " + name + " | CGPA: " + cgpa + " | " + company);
    }
}

// BST node
class Node {
    Student data;
    Node left, right;

    Node(Student s) {
        data = s;
    }
}

class BST {
    Node root;

    void insert(Student s) {
        root = insertRec(root, s);
    }

    Node insertRec(Node node, Student s) {
        if (node == null) return new Node(s);
        if (s.id < node.data.id) node.left = insertRec(node.left, s);
        else if (s.id > node.data.id) node.right = insertRec(node.right, s);
        return node;
    }

    Student search(int id) {
        Node cur = root;
        while (cur != null) {
            if (id == cur.data.id) return cur.data;
            cur = (id < cur.data.id) ? cur.left : cur.right;
        }
        return null;
    }

    void inorder(Node node) {
        if (node == null) return;
        inorder(node.left);
        node.data.display();
        inorder(node.right);
    }
}

public class Main {
    static Student[] students = new Student[100];   // Array
    static int count = 0;
    static BST bst = new BST();
    static Scanner sc = new Scanner(System.in);

    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        if (bst.search(id) != null) {
            System.out.println("ID already exists!");
            return;
        }
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();

        Student s = new Student(id, name, cgpa);
        students[count++] = s;
        bst.insert(s);
        System.out.println("Student added!");
    }

    static void displayAll() {
        if (count == 0) {
            System.out.println("No students yet.");
            return;
        }
        for (int i = 0; i < count; i++) students[i].display();
    }

    // Bubble Sort (CGPA high to low)
    static void sortByCgpa() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (students[j].cgpa < students[j + 1].cgpa) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
        System.out.println("Sorted by CGPA (highest first):");
        displayAll();
    }

    // Linear Search by name
    static void searchByName() {
        sc.nextLine();
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (students[i].name.equalsIgnoreCase(name)) {
                students[i].display();
                found = true;
            }
        }
        if (!found) System.out.println("Student not found.");
    }

    // BST search by ID
    static void searchById() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        Student s = bst.search(id);
        if (s != null) s.display();
        else System.out.println("Student not found.");
    }

    static void placeStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        Student s = bst.search(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        sc.nextLine();
        System.out.print("Enter Company name: ");
        s.company = sc.nextLine();
        System.out.println("Placement updated!");
    }

    static void showPlaced() {
        boolean any = false;
        for (int i = 0; i < count; i++) {
            if (!students[i].company.equals("Not Placed")) {
                students[i].display();
                any = true;
            }
        }
        if (!any) System.out.println("No placed students yet.");
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- College Placement Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Sort by CGPA (Bubble Sort)");
            System.out.println("4. Search by Name (Linear Search)");
            System.out.println("5. Search by ID (BST)");
            System.out.println("6. Place a Student");
            System.out.println("7. Show Placed Students");
            System.out.println("8. Show Students sorted by ID (BST Inorder)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: displayAll(); break;
                case 3: sortByCgpa(); break;
                case 4: searchByName(); break;
                case 5: searchById(); break;
                case 6: placeStudent(); break;
                case 7: showPlaced(); break;
                case 8: bst.inorder(bst.root); break;
                case 0: System.out.println("Bye!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}