package br.edu.servidor.client;

import java.io.*;
import java.net.Socket;

public class TCPClient {

    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private InputStream input;

    public void connect() throws Exception {
        socket = new Socket("localhost", 9090);
        out = new PrintWriter(socket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        input = socket.getInputStream();
    }

    public String listar() throws Exception {
        out.println("LISTAR");
        return in.readLine();
    }

    public void download(String archive) {
        out.println("DOWNLOAD " + archive);
    }

    public void receiveFile(String saveAs) throws Exception {
        FileOutputStream fos = new FileOutputStream(saveAs);
        byte[] buffer = new byte[4096];
        int bytesRead;

        while ((bytesRead = input.read(buffer)) != -1) {
            fos.write(buffer, 0, bytesRead);
        }

        fos.close();
    }

    public void close() throws Exception {
        socket.close();
    }
}