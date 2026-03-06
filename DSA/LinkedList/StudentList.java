import java.util.Scanner;

class Student {
    int rollNo;
    String sname;
    double marks;
    Student next;

    Student() {
        rollNo = 0;
        sname = null;
        marks = 0.0;
        next = null;
    }

    Student(int r, String n, double m) {
        this.rollNo = r;
        this.sname = n;
        this.marks = m;
        this.next = null;
    }
}

public class StudentList {
    Student head;

    StudentList() {
        head = null;
    }

    void create(Scanner sc) {
        Student r = null;
        System.out.println("Enter 3 students data (rollno, name, marks):");
        for (int i = 1; i <= 3; i++) {
            Student newNode = new Student(sc.nextInt(), sc.next(), sc.nextDouble());
            if (head == null) {
                head = newNode;
                r = head;
            } else {
                r.next = newNode;
                r = newNode;
            }
        }
    }

    void showList() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Student r = head;
        System.out.println("Original List:");
        while (r != null) {
            System.out.println(r.rollNo + " " + r.sname + " " + r.marks);
            r = r.next;
        }
    }

    // insert at position
    void insertNode(int rollNo, String sname, double marks, int pos) {
        Student newNode = new Student(rollNo, sname, marks);
        if (pos <= 0) {
            System.out.println("Invalid position");
            return;
        }

        if (pos == 1) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Student r = head;
        int i = 1;
        while (r != null && i < pos - 1) {
            r = r.next;
            i++;
        }

        if (r == null) {
            System.out.println("Position out of bounds");
            return;
        }

        newNode.next = r.next;
        r.next = newNode;
    }

    // delete at position
    void deleteNode(int pos) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (pos <= 0) {
            System.out.println("Invalid position");
            return;
        }
        if (pos == 1) {
            head = head.next;
            return;
        }

        Student r = head;
        int i = 1;
        while (r.next != null && i < pos - 1) {
            r = r.next;
            i++;
        }
        r.next = r.next.next;
    }

    void searchNode(int key) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Student r = head;
        boolean found = false;
        while (r != null) {
            if (r.rollNo == key) {
                System.out.println("Student found: " + r.rollNo + " " + r.sname + " " + r.marks);
                found = true;
                break;
            }
            r = r.next;
        }
        if (!found) {
            System.out.println("Student not found");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentList s = new StudentList();

        int ch;
        do {
            System.out.println("\nStudent Management System");
            System.out.print("1. Create List 2. Show List 3. Search with rollNo 4. Insert 5. Delete 6. Exit");
            System.out.println("Enter your choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    s.create(sc);
                    break;
                case 2:
                    s.showList();
                    break;
                case 3:
                    System.out.print("Enter roll no. to search: ");
                    int key = sc.nextInt();
                    s.searchNode(key);
                    break;
                case 4:
                    System.out.print("Enter roll no, name, marks, and position to insert: ");
                    s.insertNode(sc.nextInt(), sc.next(), sc.nextDouble(), sc.nextInt());
                    s.showList();
                    break;
                case 5:
                    System.out.print("Enter position to delete: ");
                    s.deleteNode(sc.nextInt());
                    s.showList();
                    break;
                case 6:
                    System.out.println("exited...");
                    break;
                default:
                    System.out.println("Enter a valid choice.");
            }
        } while (ch != 6);

        sc.close();
    }
}
