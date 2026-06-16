import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final String ARQUIVO_PADRAO = "grafo_creches.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GrafoCreches grafo = new GrafoCreches(50);

        String caminhoArquivo = args.length > 0 ? args[0] : ARQUIVO_PADRAO;

        try {
            grafo.carregarDeArquivo(caminhoArquivo);
            System.out.println("Arquivo carregado com sucesso: " + caminhoArquivo);
        } catch (IOException e) {
            System.out.println("Nao foi possivel carregar o arquivo: " + caminhoArquivo);
            System.out.println("Motivo: " + e.getMessage());
            System.out.println("O programa sera iniciado vazio. Use a opcao 5 para incluir conexoes.");
        }

        int opcao;
        do {
            System.out.println("\n===== SISTEMA DE CONEXOES ENTRE CRECHES =====");
            System.out.println("1 - Listar creches cadastradas");
            System.out.println("2 - Informar numero de conexoes partindo de cada creche");
            System.out.println("3 - Listar conexoes de uma creche em ordem crescente de distancia");
            System.out.println("4 - Informar distancia entre duas creches");
            System.out.println("5 - Incluir nova conexao entre creches");
            System.out.println("6 - Exibir matriz estatica de adjacencia");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = lerInteiro(scanner);

            switch (opcao) {
                case 1:
                    grafo.listarCreches();
                    break;
                case 2:
                    grafo.informarNumeroDeConexoes();
                    break;
                case 3:
                    System.out.print("Digite o nome da creche: ");
                    scanner.nextLine();
                    String creche = scanner.nextLine().trim();
                    grafo.listarConexoesOrdenadas(creche);
                    break;
                case 4:
                    scanner.nextLine();
                    System.out.print("Digite a primeira creche: ");
                    String origem = scanner.nextLine().trim();
                    System.out.print("Digite a segunda creche: ");
                    String destino = scanner.nextLine().trim();
                    grafo.informarDistancia(origem, destino);
                    break;
                case 5:
                    scanner.nextLine();
                    System.out.print("Digite a primeira creche: ");
                    String novaOrigem = scanner.nextLine().trim();
                    System.out.print("Digite a segunda creche: ");
                    String novoDestino = scanner.nextLine().trim();
                    System.out.print("Digite a distancia em km: ");
                    double distancia = lerDouble(scanner);
                    if (grafo.incluirConexao(novaOrigem, novoDestino, distancia)) {
                        System.out.println("Conexao incluida com sucesso.");
                    }
                    break;
                case 6:
                    grafo.exibirMatrizAdjacencia();
                    break;
                case 0:
                    System.out.println("Programa encerrado.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static int lerInteiro(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Valor invalido. Digite um numero inteiro: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static double lerDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Valor invalido. Digite um numero decimal: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}

class GrafoCreches {
    private final int capacidadeMaxima;
    private final int[][] matrizAdjacencia;
    private final String[] nomesCreches;
    private int totalCreches;
    private Conexao cabecaConexoes;

    public GrafoCreches(int capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
        this.matrizAdjacencia = new int[capacidadeMaxima][capacidadeMaxima];
        this.nomesCreches = new String[capacidadeMaxima];
        this.totalCreches = 0;
        this.cabecaConexoes = null;
    }

    public void carregarDeArquivo(String caminho) throws IOException {
        BufferedReader leitor = new BufferedReader(new FileReader(caminho));
        String linha;
        boolean lendoConexoes = false;

        while ((linha = leitor.readLine()) != null) {
            linha = linha.trim();

            if (linha.length() == 0 || linha.startsWith("#")) {
                continue;
            }

            if (linha.equalsIgnoreCase("CRECHES")) {
                lendoConexoes = false;
                continue;
            }

            if (linha.equalsIgnoreCase("CONEXOES")) {
                lendoConexoes = true;
                continue;
            }

            if (!lendoConexoes) {
                adicionarCreche(linha);
            } else {
                String[] partes = linha.split(";");
                if (partes.length != 3) {
                    System.out.println("Linha ignorada por formato invalido: " + linha);
                    continue;
                }
                String origem = partes[0].trim();
                String destino = partes[1].trim();
                double distancia = Double.parseDouble(partes[2].trim().replace(",", "."));
                incluirConexao(origem, destino, distancia);
            }
        }

        leitor.close();
    }

    public boolean adicionarCreche(String nome) {
        if (nome == null || nome.trim().length() == 0) {
            return false;
        }

        nome = nome.trim();

        if (buscarIndice(nome) != -1) {
            return true;
        }

        if (totalCreches >= capacidadeMaxima) {
            System.out.println("Nao foi possivel adicionar a creche. Capacidade maxima atingida.");
            return false;
        }

        nomesCreches[totalCreches] = nome;
        totalCreches++;
        return true;
    }

    public boolean incluirConexao(String origem, String destino, double distancia) {
        if (distancia <= 0) {
            System.out.println("A distancia deve ser maior que zero.");
            return false;
        }

        adicionarCreche(origem);
        adicionarCreche(destino);

        int indiceOrigem = buscarIndice(origem);
        int indiceDestino = buscarIndice(destino);

        if (indiceOrigem == -1 || indiceDestino == -1) {
            System.out.println("Nao foi possivel localizar uma das creches.");
            return false;
        }

        matrizAdjacencia[indiceOrigem][indiceDestino] = 1;
        matrizAdjacencia[indiceDestino][indiceOrigem] = 1;

        atualizarOuInserirConexao(indiceOrigem, indiceDestino, distancia);
        return true;
    }

    private void atualizarOuInserirConexao(int origem, int destino, double distancia) {
        Conexao atual = cabecaConexoes;

        while (atual != null) {
            if (mesmaConexao(atual, origem, destino)) {
                atual.distancia = distancia;
                return;
            }
            atual = atual.proximo;
        }

        Conexao nova = new Conexao(origem, destino, distancia);
        nova.proximo = cabecaConexoes;
        cabecaConexoes = nova;
    }

    private boolean mesmaConexao(Conexao conexao, int origem, int destino) {
        return (conexao.origem == origem && conexao.destino == destino)
                || (conexao.origem == destino && conexao.destino == origem);
    }

    public void listarCreches() {
        if (totalCreches == 0) {
            System.out.println("Nenhuma creche cadastrada.");
            return;
        }

        System.out.println("\nCreches cadastradas:");
        for (int i = 0; i < totalCreches; i++) {
            System.out.println((i + 1) + " - " + nomesCreches[i]);
        }
    }

    public void informarNumeroDeConexoes() {
        if (totalCreches == 0) {
            System.out.println("Nenhuma creche cadastrada.");
            return;
        }

        System.out.println("\nNumero de conexoes por creche:");
        for (int i = 0; i < totalCreches; i++) {
            int contador = 0;
            for (int j = 0; j < totalCreches; j++) {
                if (matrizAdjacencia[i][j] == 1) {
                    contador++;
                }
            }
            System.out.println(nomesCreches[i] + ": " + contador + " conexao(oes)");
        }
    }

    public void listarConexoesOrdenadas(String nomeCreche) {
        int indice = buscarIndice(nomeCreche);

        if (indice == -1) {
            System.out.println("Creche nao encontrada.");
            return;
        }

        ConexaoOrdenada listaOrdenada = null;
        Conexao atual = cabecaConexoes;

        while (atual != null) {
            if (atual.origem == indice || atual.destino == indice) {
                int indiceVizinho = atual.origem == indice ? atual.destino : atual.origem;
                listaOrdenada = inserirOrdenado(listaOrdenada, nomesCreches[indiceVizinho], atual.distancia);
            }
            atual = atual.proximo;
        }

        if (listaOrdenada == null) {
            System.out.println("A creche " + nomesCreches[indice] + " nao possui conexoes cadastradas.");
            return;
        }

        System.out.println("\nConexoes de " + nomesCreches[indice] + " em ordem crescente de distancia:");
        ConexaoOrdenada item = listaOrdenada;
        while (item != null) {
            System.out.printf("- %s: %.1f km%n", item.nomeCreche, item.distancia);
            item = item.proximo;
        }
    }

    private ConexaoOrdenada inserirOrdenado(ConexaoOrdenada cabeca, String nomeCreche, double distancia) {
        ConexaoOrdenada novo = new ConexaoOrdenada(nomeCreche, distancia);

        if (cabeca == null || distancia < cabeca.distancia) {
            novo.proximo = cabeca;
            return novo;
        }

        ConexaoOrdenada atual = cabeca;
        while (atual.proximo != null && atual.proximo.distancia <= distancia) {
            atual = atual.proximo;
        }

        novo.proximo = atual.proximo;
        atual.proximo = novo;
        return cabeca;
    }

    public void informarDistancia(String origem, String destino) {
        int indiceOrigem = buscarIndice(origem);
        int indiceDestino = buscarIndice(destino);

        if (indiceOrigem == -1 || indiceDestino == -1) {
            System.out.println("Uma ou ambas as creches informadas nao foram encontradas.");
            return;
        }

        Conexao atual = cabecaConexoes;
        while (atual != null) {
            if (mesmaConexao(atual, indiceOrigem, indiceDestino)) {
                System.out.printf("A distancia entre %s e %s e %.1f km.%n",
                        nomesCreches[indiceOrigem], nomesCreches[indiceDestino], atual.distancia);
                return;
            }
            atual = atual.proximo;
        }

        System.out.println("Nao existe conexao direta entre as creches informadas.");
    }

    public void exibirMatrizAdjacencia() {
        if (totalCreches == 0) {
            System.out.println("Nenhuma creche cadastrada.");
            return;
        }

        System.out.println("\nMatriz estatica de adjacencia 0/1:");
        System.out.print("        ");
        for (int i = 0; i < totalCreches; i++) {
            System.out.printf("%3d", i);
        }
        System.out.println();

        for (int i = 0; i < totalCreches; i++) {
            System.out.printf("%3d %-3s", i, "|");
            for (int j = 0; j < totalCreches; j++) {
                System.out.printf("%3d", matrizAdjacencia[i][j]);
            }
            System.out.println("  " + nomesCreches[i]);
        }
    }

    private int buscarIndice(String nome) {
        if (nome == null) {
            return -1;
        }

        for (int i = 0; i < totalCreches; i++) {
            if (nomesCreches[i].equalsIgnoreCase(nome.trim())) {
                return i;
            }
        }
        return -1;
    }
}

class Conexao {
    int origem;
    int destino;
    double distancia;
    Conexao proximo;

    Conexao(int origem, int destino, double distancia) {
        this.origem = origem;
        this.destino = destino;
        this.distancia = distancia;
        this.proximo = null;
    }
}

class ConexaoOrdenada {
    String nomeCreche;
    double distancia;
    ConexaoOrdenada proximo;

    ConexaoOrdenada(String nomeCreche, double distancia) {
        this.nomeCreche = nomeCreche;
        this.distancia = distancia;
        this.proximo = null;
    }
}
