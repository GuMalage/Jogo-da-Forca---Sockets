package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class TcpServer {

    private static final int PORTA = 5000;

    private static final String[] PALAVRAS = {
            "JAVA", "SOCKET", "FORCA", "PROGRAMA", "REDE",
            "TCP", "CLIENTE", "SERVIDOR", "PACOTE", "MENSAGEM"
    };

    public void iniciar() {
        try (BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in))) {

            String palavraSecreta = definirPalavraSecreta(teclado);
            System.out.println("Palavra secreta definida com sucesso.");

            try (ServerSocket serverSocket = new ServerSocket(PORTA)) {

                System.out.println("Aguardando conexão do cliente...");
                try (Socket socket = serverSocket.accept();
                     BufferedReader in = new BufferedReader(
                             new InputStreamReader(socket.getInputStream()));
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

                    System.out.println("Cliente conectado de " + socket.getInetAddress());
                    executarJogo(out, in, palavraSecreta);
                }

                System.out.println("Servidor encerrado.");
            }

        } catch (IOException e) {
            System.out.println("Erro no servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private String definirPalavraSecreta(BufferedReader teclado) throws IOException {
        while (true) {
            System.out.println("Informe a palavra secreta para o jogo");
            System.out.println("Caso deixe em branco será escolhida uma palavra aleatória");
            System.out.print("Palavra secreta: ");

            String linha = teclado.readLine();
            if (linha == null) {
                linha = "";
            }

            linha = linha.trim();

            if (linha.isEmpty()) {
                String aleatoria = escolherPalavra();
                System.out.println("Nenhuma palavra informada, usando palavra aleatória: " + aleatoria);
                return aleatoria;
            }

            String palavra = linha.replaceAll("\\s+", "").toUpperCase();

            if (palavra.matches("[A-ZÇÁÉÍÓÚÃÕÂÊÔ]+")) {
                return palavra;
            }

            System.out.println("Palavra inválida, use apenas letras, sem números nem símbolos.");
        }
    }

    private void executarJogo(PrintWriter out, BufferedReader in, String palavraSecreta) throws IOException {
        Set<Character> letrasUsadas = new HashSet<>();
        int tentativasRestantes = 6;
        String mensagemRodada = "Bem vindo ao jogo de Forca em TCP";

        boolean jogoAtivo = true;

        while (jogoAtivo) {
            String mascara = gerarMascara(palavraSecreta, letrasUsadas);
            String letrasUsadasStr = formatarLetrasUsadas(letrasUsadas);

            String status = "Palavra: " + mascara
                    + " | Tentativas restantes: " + tentativasRestantes
                    + " | Letras usadas: " + letrasUsadasStr
                    + " | " + mensagemRodada
                    + " | Digite uma letra, uma palavra inteira, ou ! para sair";

            out.println(status);

            String linha = in.readLine();
            if (linha == null) {
                System.out.println("Cliente desconectado.");
                break;
            }

            linha = linha.trim();
            if (linha.isEmpty()) {
                mensagemRodada = "Entrada vazia. Informe uma letra ou uma palavra.";
                continue;
            }

            if (linha.equals("!") || linha.equalsIgnoreCase("sair")) {
                out.println("FIM: Jogo encerrado pelo jogador. Palavra correta: " + palavraSecreta);
                System.out.println("Jogo encerrado pelo jogador.");
                break;
            }

            String entrada = linha.toUpperCase();

            if (entrada.length() > 1) {
                String chutePalavra = entrada.replaceAll("\\s+", "");
                if (chutePalavra.equals(palavraSecreta)) {
                    out.println("FIM: Parabéns. Você acertou a palavra: " + palavraSecreta);
                    System.out.println("Jogador venceu. Palavra: " + palavraSecreta);
                    jogoAtivo = false;
                } else {
                    tentativasRestantes--;
                    mensagemRodada = "Palavra " + chutePalavra + " incorreta.";

                    if (tentativasRestantes <= 0 && jogoAtivo) {
                        out.println("FIM: Fim de jogo. Tentativas esgotadas. Palavra correta: " + palavraSecreta);
                        System.out.println("Jogador perdeu. Palavra: " + palavraSecreta);
                        jogoAtivo = false;
                    }
                }
                continue;
            }

            char chute = entrada.charAt(0);

            if (!Character.isLetter(chute)) {
                mensagemRodada = "Informe apenas letras de A a Z.";
                continue;
            }

            if (letrasUsadas.contains(chute)) {
                mensagemRodada = "Letra " + chute + " já foi usada. Tente outra.";
                continue;
            }

            letrasUsadas.add(chute);

            if (palavraSecreta.indexOf(chute) >= 0) {
                mensagemRodada = "Boa. A letra " + chute + " existe na palavra.";
            } else {
                tentativasRestantes--;
                mensagemRodada = "Letra " + chute + " não existe na palavra.";
            }

            String novaMascara = gerarMascara(palavraSecreta, letrasUsadas);

            if (!novaMascara.contains("_")) {
                out.println("FIM: Parabéns. Você acertou a palavra: " + palavraSecreta);
                System.out.println("Jogador venceu. Palavra: " + palavraSecreta);
                jogoAtivo = false;
            }

            if (tentativasRestantes <= 0 && jogoAtivo) {
                out.println("FIM: Fim de jogo. Tentativas esgotadas. Palavra correta: " + palavraSecreta);
                System.out.println("Jogador perdeu. Palavra: " + palavraSecreta);
                jogoAtivo = false;
            }
        }
    }

    private String escolherPalavra() {
        Random r = new Random();
        int idx = r.nextInt(PALAVRAS.length);
        return PALAVRAS[idx];
    }

    private String gerarMascara(String palavra, Set<Character> letrasUsadas) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palavra.length(); i++) {
            char c = palavra.charAt(i);
            if (letrasUsadas.contains(c)) {
                sb.append(c);
            } else {
                sb.append("_");
            }
        }
        return sb.toString();
    }

    private String formatarLetrasUsadas(Set<Character> letrasUsadas) {
        if (letrasUsadas.isEmpty()) {
            return "(nenhuma)";
        }
        StringBuilder sb = new StringBuilder();
        for (char c : letrasUsadas) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(c);
        }
        return sb.toString();
    }
}
