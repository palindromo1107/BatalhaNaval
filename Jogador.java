import java.util.Scanner;

public class Jogador {

    private char[][] meuJogo;             // tabuleiro com minhas armas
    private char[][] jogoDoAdversario;    // tabuleiro com meus tiros
    private String nome;

    private Scanner scan = new Scanner(System.in);

    public Jogador(String nome) {
        this.nome = nome;
        meuJogo = new char[8][8];
        jogoDoAdversario = new char[8][8];
        iniciar();
    }

    public void iniciar() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                meuJogo[i][j] = '~';
                jogoDoAdversario[i][j] = '~';
            }
        }
    }

    public boolean verificarSeAcertou(int L, int C) {
        return meuJogo[L][C] == 'S' || meuJogo[L][C] == 'C' || meuJogo[L][C] == 'P';
    }

    public void registrarTiro(int L, int C, boolean acertou) {
        if (acertou) {
            jogoDoAdversario[L][C] = 'X';
            System.out.println("Acertou uma arma!");
        } else {
            jogoDoAdversario[L][C] = 'O';
            System.out.println("Água!");
        }
    }

    public void atirar(Jogador adversario) {

        for (int i = 0; i < 2; i++) {
            exibirJogoDoAdversario();

            System.out.print("Informe posição para atirar (ex: A3): ");
            String pos = scan.next().toUpperCase();

            int linha = pos.charAt(0) - 'A';
            int coluna = pos.charAt(1) - '1';

            boolean acertou = adversario.verificarSeAcertou(linha, coluna);

            if (acertou) {
                adversario.meuJogo[linha][coluna] = '~'; // remove arma
            }

            registrarTiro(linha, coluna, acertou);
        }
    }

    public void posicionar(char arma, int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            exibirMeuJogo();
            System.out.println("Vez de " + nome);
            System.out.print("Informe posição para '" + arma + "' (ex: A3): ");

            String pos = scan.next().toUpperCase();
            int linha = pos.charAt(0) - 'A';
            int coluna = pos.charAt(1) - '1';

            meuJogo[linha][coluna] = arma;
        }
    }

    public void tipo() {
        posicionar('S', 3);
        posicionar('C', 2);
        posicionar('P', 1);
    }

    public boolean todasArmasAfundadas() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (meuJogo[i][j] == 'S' || meuJogo[i][j] == 'C' || meuJogo[i][j] == 'P') {
                    return false;
                }
            }
        }
        return true;
    }

    public void exibirMeuJogo() {
        System.out.println("\nMEU JOGO - " + nome);
        exibirTabuleiro(meuJogo);
    }

    public void exibirJogoDoAdversario() {
        System.out.println("\nJOGO DO ADVERSÁRIO - " + nome);
        exibirTabuleiro(jogoDoAdversario);
    }

    private void exibirTabuleiro(char[][] tab) {
        System.out.print("| * | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 |\n");
        for (int i = 0; i < 8; i++) {
            System.out.print("+---+---+---+---+---+---+---+---+---+\n");
            System.out.print("| " + (char) ('A' + i) + " | ");
            for (int j = 0; j < 8; j++) {
                System.out.print(tab[i][j] + " | ");
            }
            System.out.println();
        }
    }

    public String getNome() {
        return nome;
    }
}