public class Node {
    int data;
    Node next;
    int Duracion;
    String name;

    public Node(String name, int Duracion) {
        this.data = data;
        this.next = null; 
        this.Duracion = Duracion;
        this.name = name;  
    }     
    public int getDuracion() {
        return Duracion;
    }

    public String getName() {
        return name;
    }

    
}