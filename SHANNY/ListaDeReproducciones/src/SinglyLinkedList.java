public class SinglyLinkedList {
    private Node head;
    public void addCancion(String name, int Duracion) {
        Node newNode = new Node(name, Duracion);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next!=null) {
          current= current.next;  
        }
        current.next=newNode;
    }
    public void printList(){
        Node current = head;
        while (current != null) {
            System.out.println(current.name + " - " + current.Duracion + "s");
            current = current.next;
        }
        System.out.println("null");
    }
    public void removeCancion(String name){
        if(head == null)return;
        if(head.name == name){
            head = head.next;
        }
        Node current = head;
        while (current.next != null && current.next.name.equals(current.name)) {
            current = current.next;
        }
        
        current.next = current.next.next;
    }
      public int getTotal() {
        int totalDuration = 0;
        Node current = head;
        while (current != null) {
            totalDuration += current.getDuracion();
            current = current.next;
        }
        return totalDuration;
    }
}