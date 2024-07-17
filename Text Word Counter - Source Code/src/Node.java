public class Node implements Comparable<Node> {

    //Variáveis de instância
    private Palavra palavra;
    private Node esquerda;
    private Node direita;

    //Constructor
    Node(Palavra palavra){
        this.palavra = palavra;
    }

    //Getters de acesso utilizados na classe Node
    public Palavra getPalavra(){
        return palavra;
    }

    public Node getEsquerda(){
        return esquerda;
    }

    public Node getDireita(){
        return direita;
    }


    //Setters utilizados na classe Node
    public void setEsquerda( Node esquerda ){
        this.esquerda = esquerda;
    }

    public void setDireita( Node direito ){
        this.direita = direito;
    }

    //Override de toString para fazer um pretty print dos valores, ao fazer System.out.print do objecto da classe Node.
    @ Override
    public String toString(){
        System.out.println("---------------------------------------------------------------------------");
        System.out.println();
        System.out.println("A palavra - " + palavra.getPalavraString() + " - tem um número de ocorrências de "+ palavra.getOcorrencias() +" vez(es) no texto." );
        this.palavra.getLinhas().printList();
        return "";
    }

    //Overrride de compareTo, ao comparar dois nós, ele compara na realidade as suas váriaveis de instância palavra do objecto Palavra, que é uma variável de referência da classe Node
    @Override
    public int compareTo( Node n ){
        return this.palavra.getPalavraString().compareTo(n.palavra.getPalavraString());
    }
}
