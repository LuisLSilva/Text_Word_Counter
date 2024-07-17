public class NodeList {

    //Cabeça da lista ligada
    private NodeL head;


    // Inner Classe representando um nó numa lista ligada
    private static class NodeL {
        int numero_linha;
        NodeL next;

        NodeL(int numero_linha) {
            this.numero_linha = numero_linha;
            this.next = null;
        }
    }

    //Método para adicionar um novo nó para a lista ligada
    public void add(int numero_linha) {

        NodeL newNode = new NodeL(numero_linha);

        if (head == null) {
            head = newNode;
        } else {
            NodeL current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    //Método para imprimir o conteúdo da lista ligada
    public void printList() {
        for (NodeL node = head; node != null; node = node.next) {
            System.out.println("As linhas sao:"+node.numero_linha);
        }
    }
}












