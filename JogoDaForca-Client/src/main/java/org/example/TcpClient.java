package org.example;

import java.io.*;
import java.net.Socket;

public class TcpClient implements AutoCloseable {
    private final Socket socket;
    private final BufferedReader in;
    private final PrintWriter out;
    private final BufferedReader teclado;

    public TcpClient(String host, int port) throws IOException {
        socket = new Socket(host, port);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
        teclado = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Conectado ao servidor " + host + ":" + port);
    }

    public void executar() {
        try {
            while (true) {
                String linha = in.readLine();
                if (linha == null) {
                    System.out.println("Servidor encerrou a conexão.");
                    break;
                }

                if (linha.startsWith("FIM:")) {
                    System.out.println("\n" + linha);
                    break;
                }

                System.out.println("\n" + linha);
                System.out.print(">> ");
                String chute = teclado.readLine();
                if (chute == null) break;

                out.println(chute);
            }
        } catch (IOException e) {
            System.out.println("Erro durante comunicação: " + e.getMessage());
        } finally {
            System.out.println("Cliente encerrado.");
        }
    }

    @Override
    public void close() throws IOException {
        if (!socket.isClosed()) socket.close();
    }
}
