package org.example;

import java.io.*;
import java.net.*;

public class InteractiveTcpClient {
        public static void main(String[] args) throws IOException {
            Socket socket = new Socket("localhost", 5001);

            BufferedReader serverIn = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            PrintWriter serverOut = new PrintWriter(
                    socket.getOutputStream(),
                    true
            );
            BufferedReader userInput = new BufferedReader(
                    new InputStreamReader(System.in)
            );
            new Thread(() -> {

                try {
                    String response;
                    while ((response = serverIn.readLine()) != null)
                    {
                        System.out.println("Message: " + response);
                    }

                } catch (Exception e) {

                    e.printStackTrace();
                }

            }).start();
            String msg;
            while (true) {System.out.print("You: ");
                msg = userInput.readLine();serverOut.println(msg);
            }
        }
    }