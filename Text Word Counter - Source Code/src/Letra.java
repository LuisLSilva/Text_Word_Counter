public class Letra {

    //Variáveis de instância da classe Letra
    private char letra;
    private int ocorrencia=0;
    private double frequencia;


    //Constructor da classe letra. Sempre que um objecto da Letra é instanciado, incrementa uma ocorrência da sua letra.
    public Letra(char letra){
        this.letra = letra;
        ocorrencia++;
    }

    //Setters das variáveis de instância da classe Letra
    public void setOcorrencia(){
        this.ocorrencia++;
    }

    public void setFrequencia(int totalchar){
        this.frequencia = (this.getOcorrencia() * 100.0) / totalchar;
    }

    //Getters de acesso ás variáveis de instância da classe Letra
    public char getLetra() {
        return letra;
    }

    public int getOcorrencia() {
        return ocorrencia;
    }

    public double getFrequencia() {
        return frequencia;
    }
}

