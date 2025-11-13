package org.example;

public class Main {
    public static void main(String[] args) {

        try (TcpClient client = new TcpClient("172.30.12.6", 5000)) {
            client.executar();
        } catch (Exception e) {
            System.out.println("Erro no cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
