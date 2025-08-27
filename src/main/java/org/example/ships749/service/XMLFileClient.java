package org.example.ships749.service;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.net.Socket;
import java.util.Scanner;

public class XMLFileClient {

    private static DataOutputStream dos = null;
    private static DataInputStream dis = null;

    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 9000)) {
            System.out.println("Connected to server");

            dis = new DataInputStream(socket.getInputStream());
            dos = new DataOutputStream(socket.getOutputStream());

            String directoryPath = "C:\\Users\\Andrej\\IdeaProjects\\Web-services-Assessment-Task-22\\Praktinis_Client\\src\\main\\resources\\db\\changelog\\";

            // Ask user to type the file name
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter the XML file name to send: ");
            String fileName = scanner.nextLine().trim();

            String fullPath = directoryPath + fileName;

            File file = new File(fullPath);
            if (!file.exists()) {
                System.out.println("File not found: " + fullPath);
                return;
            }

            // Send file name first
            dos.writeUTF(fileName);
            dos.flush();

            System.out.println("Sending the XML File to the Server: " + fullPath);
            sendFile(fullPath);

            // Receive confirmation from server
            String confirmation = dis.readUTF();
            System.out.println("Server: " + confirmation);

        } catch (Exception e) {
            System.out.println("Client error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (dis != null) dis.close();
                if (dos != null) dos.close();
            } catch (Exception e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    private static void sendFile(String path) throws Exception {
        int bytes;
        File file = new File(path);

        FileInputStream fileInputStream = new FileInputStream(file);

        // Send file size first
        dos.writeLong(file.length());
        dos.flush();
        System.out.println("Sending file of size: " + file.length() + " bytes");

        byte[] buffer = new byte[4 * 1024]; // 4 KB buffer
        while ((bytes = fileInputStream.read(buffer)) != -1) {
            dos.write(buffer, 0, bytes);
            dos.flush();
        }

        fileInputStream.close();
        System.out.println("File transfer completed");
    }
}



/*package lt.viko.eif.ddzikevic.service;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.net.Socket;

public class XMLFileClient {

    private static DataOutputStream dos = null;
    private static DataInputStream dis = null;

    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 9000)) {
            System.out.println("Connected to server");

            dis = new DataInputStream(socket.getInputStream());
            dos = new DataOutputStream(socket.getOutputStream());

            String xmlFilePath = "db.changelog-ship.xml";

            System.out.println("Sending the XML File to the Server: " + xmlFilePath);
            sendFile(xmlFilePath);

            dis.close();
            dos.close();
        } catch (Exception e) {
            System.out.println("Client error " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void sendFile(String path) throws Exception {
        int bytes = 0;
        File file = new File(path);

        if(!file.exists()) {
            System.out.println("File not found: " + path);
            throw new Exception("File not found: " + path);
        }

        FileInputStream fileInputStream = new FileInputStream(file);

        dos.writeLong(file.length());
        System.out.println("Sending file of size: " + file.length() + " bytes");

        byte[] buffer = new byte[4 * 1024];
        while ((bytes = fileInputStream.read(buffer)) != -1) {
            dos.write(buffer, 0, bytes);
            dos.flush();
        }

        fileInputStream.close();
        System.out.println("File transfer completed");

    }


}
*/