public class App {
    public static void main(String[] args) throws Exception {
        
        SinglyLinkedList playlist = new SinglyLinkedList();
        playlist.addCancion("Dream", 205);
        playlist.addCancion("Tenage Dream", 250);
        playlist.addCancion("Cosmic", 205);

        System.out.println("Lista de reproduccion:");
        playlist.printList();
        System.out.println("Total Duration: " + playlist.getTotal() + "s");
        playlist.removeCancion("Tenage Dream");
        System.out.println("  Actualizada:");
        playlist.printList();
        System.out.println("Duracion total: " + playlist.getTotal() + "s");
    }
}