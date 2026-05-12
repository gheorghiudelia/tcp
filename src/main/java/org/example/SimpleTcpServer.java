package org.example;

import java.io.*;
import java.net.*;

public class SimpleTcpServer {

    static Socket client1;
    static Socket client2;

    public static void main(String[] args) throws IOException {

        int port = 5001;

        ServerSocket serverSocket = new ServerSocket(port);

        System.out.println("Waiting for client 1...");
        client1 = serverSocket.accept();
        System.out.println("Client 1 connected!");

        System.out.println("Waiting for client 2...");
        client2 = serverSocket.accept();
        System.out.println("Client 2 connected!");

        new ClientHandler(client1, client2).start();
        new ClientHandler(client2, client1).start();
    }

    static class ClientHandler extends Thread {
        Socket fromClient;
        Socket toClient;

        ClientHandler(Socket fromClient, Socket toClient) {

            this.fromClient = fromClient;
            this.toClient = toClient;
        }
        public void run() {
            try {

                BufferedReader in = new BufferedReader(
                        new InputStreamReader(fromClient.getInputStream())
                );

                PrintWriter out = new PrintWriter(
                        toClient.getOutputStream(),
                        true
                );
                String msg;
                while ((msg = in.readLine()) != null) {

                    System.out.println("Received: " + msg);

                    out.println(msg);
                }
            } catch (Exception e) {

                e.printStackTrace();
            }
        }
    }
}