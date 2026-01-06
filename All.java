package P400;
import java.util.*;

public class All {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Static 1D Array");
            System.out.println("2. Static 2D Array");
            System.out.println("3. Dynamic 1D Array");
            System.out.println("4. Dynamic 2D Array");
            System.out.println("5. Singly Linked List");
            System.out.println("6. Doubly Linked List");
            System.out.println("7. Circular Singly Linked List");
            System.out.println("8. Circular Doubly Linked List");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> static1D();
                case 2 -> static2D();
                case 3 -> dynamic1D();
                case 4 -> dynamic2D();
                case 5 -> singlyListMenu();
                case 6 -> doublyListMenu();
                case 7 -> circularSinglyMenu();
                case 8 -> circularDoublyMenu();
                case 0 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    // 1️⃣ Static 1D Array
    static void static1D() {
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.println("Array elements:");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }

    // 2️⃣ Static 2D Array
    static void static2D() {
        System.out.print("Enter rows: ");
        int r = sc.nextInt();
        System.out.print("Enter columns: ");
        int c = sc.nextInt();
        int[][] arr = new int[r][c];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                arr[i][j] = sc.nextInt();

        System.out.println("Matrix:");
        for (int[] row : arr) {
            for (int val : row)
                System.out.print(val + " ");
            System.out.println();
        }
    }

    // 3️⃣ Dynamic 1D Array (using ArrayList)
    static void dynamic1D() {
        ArrayList<Integer> list = new ArrayList<>();
        int ch;
        do {
            System.out.println("\n-- Dynamic 1D Array --");
            System.out.println("1. Add Element");
            System.out.println("2. Remove Element");
            System.out.println("3. Display Elements");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter value: ");
                    list.add(sc.nextInt());
                }
                case 2 -> {
                    if (list.isEmpty()) System.out.println("List empty!");
                    else {
                        System.out.print("Enter index to remove: ");
                        int i = sc.nextInt();
                        if (i >= 0 && i < list.size()) list.remove(i);
                        else System.out.println("Invalid index!");
                    }
                }
                case 3 -> System.out.println("Elements: " + list);
            }
        } while (ch != 0);
    }

    // 4️⃣ Dynamic 2D Array (using ArrayList of ArrayLists)
    static void dynamic2D() {
        ArrayList<ArrayList<Integer>> matrix = new ArrayList<>();
        int ch;
        do {
            System.out.println("\n-- Dynamic 2D Array --");
            System.out.println("1. Add Row");
            System.out.println("2. Display Matrix");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1 -> {
                    ArrayList<Integer> row = new ArrayList<>();
                    System.out.print("Enter number of columns: ");
                    int cols = sc.nextInt();
                    System.out.println("Enter " + cols + " elements:");
                    for (int i = 0; i < cols; i++) row.add(sc.nextInt());
                    matrix.add(row);
                }
                case 2 -> {
                    System.out.println("Matrix:");
                    for (ArrayList<Integer> row : matrix)
                        System.out.println(row);
                }
            }
        } while (ch != 0);
    }

    // 5️⃣ Singly Linked List
    static void singlyListMenu() {
        SinglyList list = new SinglyList();
        int ch;
        do {
            System.out.println("\n-- Singly Linked List --");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Display");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter value: ");
                    list.insert(sc.nextInt());
                }
                case 2 -> list.delete();
                case 3 -> list.display();
            }
        } while (ch != 0);
    }

    // 6️⃣ Doubly Linked List
    static void doublyListMenu() {
        DoublyList list = new DoublyList();
        int ch;
        do {
            System.out.println("\n-- Doubly Linked List --");
            System.out.println("1. Insert");
            System.out.println("2. Delete Last");
            System.out.println("3. Display");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter value: ");
                    list.insert(sc.nextInt());
                }
                case 2 -> list.deleteLast();
                case 3 -> list.display();
            }
        } while (ch != 0);
    }

    // 7️⃣ Circular Singly Linked List
    static void circularSinglyMenu() {
        CircularSingly list = new CircularSingly();
        int ch;
        do {
            System.out.println("\n-- Circular Singly Linked List --");
            System.out.println("1. Insert");
            System.out.println("2. Display");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter value: ");
                    list.insert(sc.nextInt());
                }
                case 2 -> list.display();
            }
        } while (ch != 0);
    }

    // 8️⃣ Circular Doubly Linked List
    static void circularDoublyMenu() {
        CircularDoubly list = new CircularDoubly();
        int ch;
        do {
            System.out.println("\n-- Circular Doubly Linked List --");
            System.out.println("1. Insert");
            System.out.println("2. Display");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter value: ");
                    list.insert(sc.nextInt());
                }
                case 2 -> list.display();
            }
        } while (ch != 0);
    }
}

// ✅ Singly Linked List
class SinglyList {
    class Node {
        int data; Node next;
        Node(int d) { data = d; }
    }
    Node head;

    void insert(int val) {
        Node n = new Node(val);
        if (head == null) head = n;
        else {
            Node t = head;
            while (t.next != null) t = t.next;
            t.next = n;
        }
        System.out.println(val + " inserted.");
    }

    void delete() {
        if (head == null) System.out.println("Empty list!");
        else {
            System.out.println("Deleted: " + head.data);
            head = head.next;
        }
    }

    void display() {
        if (head == null) System.out.println("List empty!");
        else {
            Node t = head;
            while (t != null) {
                System.out.print(t.data + " -> ");
                t = t.next;
            }
            System.out.println("null");
        }
    }
}

// ✅ Doubly Linked List
class DoublyList {
    class DNode {
        int data; DNode prev, next;
        DNode(int d) { data = d; }
    }
    DNode head, tail;

    void insert(int val) {
        DNode n = new DNode(val);
        if (head == null) head = tail = n;
        else {
            tail.next = n;
            n.prev = tail;
            tail = n;
        }
        System.out.println(val + " inserted.");
    }

    void deleteLast() {
        if (tail == null) System.out.println("Empty list!");
        else {
            System.out.println("Deleted: " + tail.data);
            tail = tail.prev;
            if (tail != null) tail.next = null;
            else head = null;
        }
    }

    void display() {
        DNode t = head;
        if (t == null) System.out.println("Empty list!");
        else {
            while (t != null) {
                System.out.print(t.data + " <-> ");
                t = t.next;
            }
            System.out.println("null");
        }
    }
}

// ✅ Circular Singly Linked List
class CircularSingly {
    class Node {
        int data; Node next;
        Node(int d) { data = d; }
    }
    Node last;

    void insert(int val) {
        Node n = new Node(val);
        if (last == null) {
            last = n;
            n.next = n;
        } else {
            n.next = last.next;
            last.next = n;
            last = n;
        }
        System.out.println(val + " inserted.");
    }

    void display() {
        if (last == null) {
            System.out.println("List empty!");
            return;
        }
        Node t = last.next;
        do {
            System.out.print(t.data + " -> ");
            t = t.next;
        } while (t != last.next);
        System.out.println("(back to start)");
    }
}

// ✅ Circular Doubly Linked List
class CircularDoubly {
    class Node {
        int data; Node next, prev;
        Node(int d) { data = d; }
    }
    Node head;

    void insert(int val) {
        Node n = new Node(val);
        if (head == null) {
            head = n;
            n.next = n.prev = n;
        } else {
            Node tail = head.prev;
            tail.next = n;
            n.prev = tail;
            n.next = head;
            head.prev = n;
        }
        System.out.println(val + " inserted.");
    }

    void display() {
        if (head == null) {
            System.out.println("List empty!");
            return;
        }
        Node t = head;
        do {
            System.out.print(t.data + " <-> ");
            t = t.next;
        } while (t != head);
        System.out.println("(back to head)");
    }
}
