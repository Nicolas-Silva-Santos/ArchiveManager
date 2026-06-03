package br.edu.servidor.network;

import java.io.*;
import java.net.*;
import java.util.List;

public class TCPServidor {

    public static void main(String[] args) throws IOException {

        ServerSocket serverSocket = new ServerSocket(9090);
        System.out.println("Server is running and waiting for client connection...");

        FileManager fileManager = new FileManager();

        while (true) {
            Socket client = serverSocket.accept();

            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true);

            String cmd = in.readLine();

            if (cmd != null && cmd.equals("LISTAR")) {
                List<String> files = fileManager.listFiles();
                out.println(files);
            }

            else if (cmd != null && cmd.startsWith("DOWNLOAD")) {
                String fileName = cmd.split(" ")[1];
                sendFiles(fileManager.getFile(fileName), client);
            }

            client.close();
        }
    }

    public static void sendFiles(File file, Socket client) throws IOException {
        FileInputStream fis = new FileInputStream(file);
        OutputStream output = client.getOutputStream();

        byte[] buffer = new byte[4096];
        int bytesRead;

        while ((bytesRead = fis.read(buffer)) != -1) {
            output.write(buffer, 0, bytesRead);
        }

        fis.close();
        output.flush();
    }
}