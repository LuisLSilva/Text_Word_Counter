import com.opencsv.CSVWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    //Array onde guarda as letras do alfabeto da Classe Letra.
    private Letra[] charFrequency = new Letra[26];

    //Array para onde é passado a valor mais alto da Fila com prioridade.
    private Letra[] listaCarac;

    //Varíável que conta a totalidade dos caracteres lidos.
    private int charCount = 0;

    //Váriavel que guarda o nome de ficheiro lido do ficheiro .txt
    private String nome_ficheiro;

    //Variável que conta a totalidade das palavras.
    private int totalcntpal;


    //Método que retira um elemento de cada vez da fila com prioridade e constroi uma lista ordenada de forma decrescente num array
    public void caracteresLista() {

        System.out.println("Escolha quantos caracteres da lista ordenada deseja ver?");
        Scanner inputN = new Scanner(System.in);
        System.out.print("R:");
        int num = inputN.nextInt();

        //Cria-se um novo array com o tamanho do número de caracteres escolhidos e retirados da fila com prioridade
        listaCarac = new Letra[num];
        System.out.println();

        //Passa o maior elemento da raiz e passa para um novo array, a raiz passa a null e reconstroi-se o nosso heap para poder novamente retirar o maior elemento para o array.
        for(int i=0; i<num; i++) {
            listaCarac[i] = charFrequency[0];
            charFrequency[0]=null;
            toHeap(charFrequency);
        }

        //Imprime a lista ordenada com os caracteres que mais ocorrem.
        System.out.println("[Lista dos "+num+" caracteres que mais ocorrem na lista:]");
        for(int j=0; j<listaCarac.length; j++){
            if(listaCarac[j]!=null) {
                System.out.println("Posição:" + (j + 1) + " - tem a letra: " + listaCarac[j].getLetra() + " - com um número de ocorrências: " + listaCarac[j].getOcorrencia() + " - e uma frequência: " + String.format("%.2f", listaCarac[j].getFrequencia()) + "%");
            }
        }
    }

    //Métodos que transforma o array de caracteres numa estrutura de fila com prioridade (árvore binária do tipo max heap)
    private void toHeap(Letra[] array) {
        int limiteArray = array.length;

        // Começa de a partir da última não folha e faz heapify todos os nós em ordem inversa
        for (int i = (limiteArray / 2)-1; i >= 0; i--) {
            heapify(array, limiteArray, i);
        }
    }

    private void heapify(Letra[] array, int heapSize, int rootIndex) {
        int largest = rootIndex;
        int leftChild = 2 * rootIndex + 1;
        int rightChild = 2 * rootIndex + 2;

        // Compara com o filho esquerdo
        if (leftChild < heapSize && array[leftChild] != null &&
                (array[largest] == null || array[leftChild].getOcorrencia() > array[largest].getOcorrencia())) {
            largest = leftChild;
        }

        // Compara com o filho direito
        if (rightChild < heapSize && array[rightChild] != null &&
                (array[largest] == null || array[rightChild].getOcorrencia() > array[largest].getOcorrencia())) {
            largest = rightChild;
        }

        // Se o maior número não está na raiz, troca e heapify recursirvamente afecta a sub árvore
        if (largest != rootIndex) {
            troca(array, rootIndex, largest);
            heapify(array, heapSize, largest);
        }
    }

    //Faz a troca para que a raiz seja o maior número
    private void troca(Letra[] array, int i, int j) {
        Letra temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }


    //Imprime a estrutura de fila com prioridade (árvore binária do tipo max heap)
    private void printHeap(){
        System.out.println();
        System.out.println("Frequência de caracteres:");
        for (int i = 0; i < charFrequency.length; i++) {
            if(charFrequency[i]!=null) {
                System.out.println("Posicção: "+i+" - A letra - " + charFrequency[i].getLetra() + " - ocorre o número:" + charFrequency[i].getOcorrencia() + " -- Frequencia: "+ String.format("%.2f", charFrequency[i].getFrequencia()) );
            }
        }
    }

    //Pesquisa na árvore binária uma palavra inserida
    public Node pesquisa(Node raiz, String palavra) {
        if (raiz == null) {
            return null;
        } else {
            String currentWord = raiz.getPalavra().getPalavraString();
            int comparison = currentWord.compareToIgnoreCase(palavra);

            if (comparison == 0) {
                return raiz;
            } else if (comparison > 0) {
                return pesquisa(raiz.getEsquerda(), palavra);
            } else {
                return pesquisa(raiz.getDireita(), palavra);
            }
        }
    }


    //Método que conta os caracteres e o seu número de ocorrências
    private void contaCaractersFreq(String text) {
        Letra letra;

        //Lê cada linha com texto, converte o texto para um array de char, e cada iteração lê uma letra.
        // Conta a letra e pesquisa a letra. Se existir incrementa só a ocorrência, caso não exista instancia um novo objecto da classe Letra e insere a letra, conta uma ocorrência.
        for (char c : text.toCharArray()) {

            charCount++;
            letra = pesquisaNoArray(c);

            if (letra == null) {
                letra = new Letra(c);
                inserenoArray(letra);
            } else {
                letra.setOcorrencia();
            }
        }
    }

    //Método que pesquisa se uma letra já, se encontra no array de Letras ou não.
    public Letra pesquisaNoArray(char c){

        //Procura pela a letra no array, se encontrar devolve a letra, caso contrário retorna null.
        for(int i=0; i<charFrequency.length; i++){
            if(charFrequency[i] != null && c == charFrequency[i].getLetra() ){

                return charFrequency[i];
            }
        }

        return null;
    }

    //Método para inserir o objecto letra no array de Letras charFrequency
    public void inserenoArray(Letra letra){

        for(int i=0; i<charFrequency.length; i++){
            if(charFrequency[i]==null){
                charFrequency[i]= letra;
                break;
            }
            //A lista nunca estará cheia, caso aconteça existiu um erro. Pois charFrequency tem 26 posicções correspondente ao alfabeto.
            else if(charFrequency[charFrequency.length-1]!=null) {
                System.out.println("A lista está cheia.");
            }
        }
    }

    //Método que insere a contagem total lida de caracteres em todas as instâncias de Letra
    public void insereFrequencia(){

        //Insere a contagem total
        for(int i=0; i<charFrequency.length; i++){
            if(charFrequency[i]!=null){
                charFrequency[i].setFrequencia(charCount);
            }
        }
    }


    //Método que insere um valor na árvore binária após a comparação de valores, neste caso compara strings de palavras da classe Palavra
    public Node insereNo( Node raiz, Node novo ){

        if( raiz == null ){
            raiz = novo;
        }
        else{
            if( novo.compareTo(raiz)<0)   {
                raiz.setEsquerda( insereNo( raiz.getEsquerda(), novo ));
            }
            else{
                raiz.setDireita( insereNo( raiz.getDireita(), novo ));
            }
        }
        return raiz;
    }

    //Método que imprime a árvore binária em Ordem (Nó esquerdo, raiz, nó direito)
    public void visitaEmOrdem( Node a ){
        if( a != null ){
            visitaEmOrdem( a.getEsquerda() );
            System.out.println( a );
            visitaEmOrdem( a.getDireita() );
        }
    }

    //Método que exporta os resultados para um ficheiro de extensão .csv
    public void exportarCSV(String filePath) {
        // cria o ficheiro .csv
        File file = new File(filePath);
        try {
            // Cria o objeto FileWriter com file como parametro
            FileWriter outputfile = new FileWriter(file);

            //Cria CSVWriter objecto filewriter como parametro
            CSVWriter writer = new CSVWriter(outputfile, ';',
                    CSVWriter.NO_QUOTE_CHARACTER,
                    CSVWriter.DEFAULT_ESCAPE_CHARACTER,
                    CSVWriter.DEFAULT_LINE_END);


            // Adiciona um header dentro do ficheiro .csv com o ficheiro lido
            String[] head1 = { "Ficheiro Lido:", nome_ficheiro};
            writer.writeNext(head1);

            //Cria dois espaços brancos nas células do ficheiro .csv. Feito apenas os dados serem melhor legivel no ficheiro.
            for(int i=0; i<2; i++) {
                String[] space2 = {"", ""};
                writer.writeNext(space2);
            }

            // Adiciona um header dentro do ficheiro .csv com o ficheiro lido
            String[] head2 = { "Nr. Total de Palavras:", ""+totalcntpal};
            writer.writeNext(head2);

            // Adiciona um header dentro do ficheiro .csv com o ficheiro lido
            String[] head3 = {"Nr. Total de Caracteres:", ""+charCount};
            writer.writeNext(head3);

            //Cria dois espaços brancos nas células do ficheiro .csv. Feito apenas os dados serem melhor legivel no ficheiro.
            for(int i=0; i<2; i++) {
                String[] space2 = {"", ""};
                writer.writeNext(space2);
            }


            // Adiciona um header dentro do ficheiro .csv
            String[] head4 = { "Letra", "Nr. de Ocorrencia", "Frequencia"};
            writer.writeNext(head4);


            //Passa o conteúdo do array da lista ordenada de caracteres que mais ocorrem no texto lido, para escrever nas células do ficheiro .csv.
            for(int i=0; i<listaCarac.length; i++) {
                if(listaCarac[i] != null) {
                    String[] data = {"" + listaCarac[i].getLetra(), "" + listaCarac[i].getOcorrencia(), "" + String.format("%.2f%%", listaCarac[i].getFrequencia())};
                    writer.writeNext(data);
                }
            }

            System.out.println("Os dados foram exportados para o ficheiro data.csv com sucesso.");

            //Fechar a ligação
            writer.close();
        }
        catch (IOException e) {
            System.out.println("Não foi possível criar o ficheiro.");
            e.printStackTrace();
        }
    }

    //Método que faz a leitura do texto apartir de um ficheiro .txt
    public Node LerTexto(Node raiz) throws IOException {

        Scanner conteudoFicheiro = new Scanner(System.in);
        Ficheiro ficheiro = new Ficheiro();
        String linha = null;
        int numero_linha = 0;
        totalcntpal = 0;
        Node node = null;
        String a[];

        System.out.println("Qual o nome do ficheiro para ler?");

        //Tenta abrir o ficheiro que o utilizador pretende ler o seu conteúdo de texto.
        try {
            nome_ficheiro = conteudoFicheiro.nextLine();
            ficheiro.abreLeitura(nome_ficheiro);
        } catch (IOException e) {
            System.out.println("O nome do ficheiro introduzido, não existe.");
            return null;
        }

        System.out.println();
        System.out.println("Conteúdo do Ficheiro:");
        System.out.println();

        //Lê o conteudo do ficheiro .txt, linha a linha até a linha ser null.
        do {

            linha = ficheiro.leLinha();
            numero_linha++;

            if (linha != null && !linha.trim().isEmpty()) {

                //Le cada linha e exclui, tudo que não seja caracteres alfabetico e passa para carateres minúsculos, cortando espaços delimitadores para não criar falsas contagens de espaços
                //e criação de espaços brancos na árvore binária.
                linha = linha.replaceAll("[^a-zA-Z]", " ").toLowerCase().trim();
                a = linha.split("\\s+");
                System.out.println("Linha número: " + numero_linha + " - " + linha);

                for (int i = 0; i < a.length; i++) {
                    //Pesquisa pela a palavra na árvore binária
                    node = pesquisa(raiz, a[i]);

                    //Se não estiver na árvore binária, insere o nó, caso já esteja, aumenta-se o número ocorrência e a linha que surjiu.
                    if (node == null) {
                        Palavra palavra = new Palavra(a[i], numero_linha);
                        node = new Node(palavra);
                        raiz = insereNo(raiz, node);
                    } else {
                        node.getPalavra().setOcorrencias();
                        node.getPalavra().getLinhas().add(numero_linha);
                    }
                }

                //Conta o número de palavras de cada linha.
                totalcntpal += a.length;

                //Conta a frequência dos carateres alfabéticos.
                contaCaractersFreq(linha.replace(" ", ""));
            }
        }
        while (linha != null) ;

        //Mostra a informação de quantas palavras e caracteres tem o texto na sua totalidade.
        System.out.println();
        System.out.println("O texto tem a totalidade de " + totalcntpal + " palavras e " + charCount + " caracteres.");

        //Após ler todos os caracteres, sabe-se o número total de caracteres, podendo calcular através de este método a frequência de cada letra.
        insereFrequencia();

        return raiz;
    }



    public static void main(String[] args) throws IOException {

        Main main= new Main();
        Node raiz = null;

        do {

            try {
                System.out.println();
                System.out.println("Escolha uma opção:");
                System.out.println("1 - Carregar um ficheiro .txt e ler seu conteúdo.");
                System.out.println("2 - Lista de Palavras na árvore binária, o número de ocorrências e a linhas que se pode encontrar as palavras no texto.");
                System.out.println("3 - Procurar por uma palavra na árvore binária.");
                System.out.println("4 - Imprime os valores da Fila com Prioridade implementado com árvore binária tipo heap.");
                System.out.println("5 - Imprime o número de caracteres desejados da lista de caracteres mais ocorrentes.");
                System.out.println("6 - Exportar os resultados em ficheiro .CSV");
                System.out.println("7 - Sair do programa.");
                System.out.println();
                Scanner input = new Scanner(System.in);
                System.out.print("R:");
                int num = input.nextInt();


                switch (num) {

                    case 1:
                        System.out.println("[ 1. -- Carregar um ficheiro .txt e ler seu conteúdo. -- ]");
                        System.out.println();
                        raiz = main.LerTexto(raiz);

                        break;

                    case 2:
                        System.out.println("[ 2. -- Lista de Palavras na árvore binária, o número de ocorrências e a linhas que se pode encontrar as palavras no texto. -- ]");
                        System.out.println();

                        //Se a árvore não estiver vazia, imprime todos os seus valores
                        if (raiz != null) {
                            main.visitaEmOrdem(raiz);
                        } else {
                            System.out.println("Não foi carregado nenhum ficheiro de texto. Por favor, carregue um ficheiro de texto. ");
                        }

                        break;

                    case 3:
                        System.out.println("[ 3. -- Procurar por uma palavra na árvore binária. -- ]");
                        System.out.println();

                        //Se a árvore binária não estiver vazia, é possivel introduzir uma palavra e pesquisar a palavra na árvore binária. Caso encontre, devolve a palavra, o número de ocorrências e as linhas onde se encontram no texto.
                        if(raiz!= null){
                            Scanner sc = new Scanner(System.in);
                            System.out.println("Introduza a palavra:");
                            String palavra = sc.next();
                            Node resultPesquisa = main.pesquisa(raiz, palavra);

                            if( resultPesquisa != null ){
                                System.out.println("Encontrado:");
                                System.out.println("A palavra - "+ resultPesquisa.getPalavra().getPalavraString() + " - ocorre " +resultPesquisa.getPalavra().getOcorrencias()+" vezes no texto.");
                                resultPesquisa.getPalavra().getLinhas().printList();
                            }
                            else{
                                System.out.println( "A palavra não se encontra na árvore." );
                            }
                        } else {
                            System.out.println("Não foi carregado nenhum ficheiro de texto. Por favor, carregue um ficheiro de texto. ");
                        }

                        break;

                    case 4:

                        System.out.println("[ 4. -- Imprime os valores da Fila com Prioridade implementado com árvore binária tipo heap. -- ]");
                        System.out.println();
                        if(raiz!= null) {
                            //Transforma o array numa estrutura de uma árvore binária do tipo max heap.
                            main.toHeap(main.charFrequency);
                            //Imprime a lista na estrutura da árvore binária do tipo max heap.
                            main.printHeap();
                        } else{
                            System.out.println("Não foi carregado nenhum ficheiro de texto. Por favor, carregue um ficheiro de texto. ");
                        }

                        break;

                    case 5:

                        System.out.println("[ 5. -- Imprime o número de caracteres desejados da lista de caracteres mais ocorrentes. -- ]");
                        System.out.println();
                        if(raiz!= null) {
                            //Transforma o array numa estrutura de uma árvore binária do tipo max heap.
                            main.toHeap(main.charFrequency);
                            //Evoca o método que cria um novo array e remove o primeiro elemento da fila com prioridade.
                            main.caracteresLista();
                        } else{
                            System.out.println("Não foi carregado nenhum ficheiro de texto. Por favor, carregue um ficheiro de texto. ");
                        }

                        break;

                    case 6:

                        System.out.println("[ 6. -- Exportar os resultados da opção [5] em ficheiro .CSV -- ]");
                        System.out.println();
                        if(raiz!= null) {
                            if(main.listaCarac != null) {
                                System.out.println();
                                System.out.println("Introduza o nome do ficheiro que deseja criar?");
                                Scanner inputNF = new Scanner(System.in);
                                String nome_ficheiro_csv = inputNF.next();

                                main.exportarCSV(nome_ficheiro_csv + ".csv");
                            }
                            else{
                                System.out.println("Necessita de ordenar a lista primeiro na opção [5] antes de exportar os resultado.");
                            }
                        } else {
                            System.out.println("Não foi carregado nenhum ficheiro de texto. Por favor, carregue um ficheiro de texto. ");
                        }

                        break;

                    case 7:
                        System.out.println("[ -- Programa terminado -- ].");
                        System.exit(0);

                    default:
                        System.out.println();
                        System.out.println("A opção que introduziu não existe. Por favor, escolha uma opção de 1 a 7.");
                }
            }
            catch(InputMismatchException e){
                System.out.println();
                System.out.println("A escolha é numérica. Por favor, introduza uma opção de 1 a 7.");
                System.out.println();
            }

        }  while(true);
    }
}
