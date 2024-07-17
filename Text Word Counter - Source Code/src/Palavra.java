public class Palavra {

    //Variáveis de instância
    private String palavraString;
    private int ocorrencias;
    private NodeList linhas;


    //Constructor - Após a evocação do contructor da classe Palavra, a sua lista ligada é também instanciada, adicionando logo o primeiro número de linha.
    Palavra(String palavraString, int numero_linha){
        this.palavraString = palavraString;
        this.ocorrencias++;
        this.linhas = new NodeList();
        this.linhas.add(numero_linha);
    }

    //Setter de ocorrências da variável de instância da classe Palavra
    public void setOcorrencias(){

        this.ocorrencias++;
    }

    //Getters de acesso das variaveis de instância da classe Palavra
    public String getPalavraString(){
        return this.palavraString;
    }

    public int getOcorrencias(){
        return this.ocorrencias;
    }

    public NodeList getLinhas() {
        return linhas;
    }

}
