package com.company.workbridge;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 * Trivial client for the date server.
 */
public class SocketClientEx {

    /**
     * Runs the client as an application.  First it displays a dialog
     * box asking for the IP address or hostname of a host running
     * the date server, then connects to it and displays the date that
     * it serves.
     */
    public static void main(String[] args) {
        String serverAddress = JOptionPane.showInputDialog(
                "Enter IP Address of a machine that is\n" +
                        "running the date service on port 9090:");
        try (Socket s = new Socket(serverAddress, 9090);
             BufferedReader input =
                     new BufferedReader(new InputStreamReader(s.getInputStream()))) {
            String answer = input.readLine();
            JOptionPane.showMessageDialog(null, answer);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.exit(0);
    }
}
