public class Main {

    public static void main(String[] args) {
        Jogador jogador1 = new Jogador("jogador1");
        Jogador jogador2 = new Jogador("jogador2");

        jogador1.tipo();
        jogador2.tipo();

        while (true) {
            jogador1.atirar(jogador2);
            if (jogador2.todasArmasAfundadas()) {
                System.out.println(jogador1.getNome() + " venceu!");
                break;
            }

            jogador2.atirar(jogador1);
            if (jogador1.todasArmasAfundadas()) {
                System.out.println(jogador2.getNome() + " venceu!");
                break;
            }
        }

    }

}