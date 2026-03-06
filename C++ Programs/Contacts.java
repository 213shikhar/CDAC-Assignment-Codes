class Node {
    String name;
    String phone;
    Node next;

    Node(String name, String phone) {
        this.name = name;
        this.phone = phone;
        this.next = null;
    }
}
class PhoneContacts {
    private Node head;
    public void insertNode(String name, String phone) {
        Node newNode = new Node(name, phone);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }
    public void deleteNode(String name) {
        if (head == null) {
            System.out.println("contact list is empty");
            return;
        }
        if (head.name.equalsIgnoreCase(name)) {
            head = head.next;
            System.out.println("contact deleted");
            return;
        }
        Node current = head;
        while (current.next != null && !current.next.name.equalsIgnoreCase(name)) {
            current = current.next;
        }
        if (current.next == null) {
            System.out.println("contact not found");
        } else {
            current.next = current.next.next;
            System.out.println("contact deleted");
        }
    }
    public void displayNodes() {
        if (head == null) {
            System.out.println("No contacs");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.println("Name: " + temp.name + ", Phone: " + temp.phone);
            temp = temp.next;
        }
    }
}
public class Contacts {
    public static void main(String[] args) {
        PhoneContacts Nodes = new PhoneContacts();
        Nodes.insertNode("Shikhar", "8368310568");
        Nodes.insertNode("Neha", "1234657890");
        Nodes.insertNode("Devika", "789456132");
        System.out.println("All Contacs:");
        Nodes.displayNodes();
        System.out.println("\nDeleting Neha:");
        Nodes.deleteNode("Neha");
        System.out.println("\nUpdated Contacts List:");
        Nodes.displayNodes();
    }
}