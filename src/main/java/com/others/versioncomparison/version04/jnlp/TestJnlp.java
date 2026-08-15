//package com.java.versioncomparison.version04.jnlp;
//
//import java.awt.BorderLayout;
//import java.awt.Container;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//import java.net.MalformedURLException;
//import java.net.URL;
//
//import jakarta.jnlp.BasicService;
//import jakarta.jnlp.ServiceManager;
//import jakarta.jnlp.UnavailableServiceException;
//import javax.swing.JButton;
//import javax.swing.JFrame;
//import javax.swing.JLabel;
//
//public class TestJnlp {
//
//    static BasicService basicService = null;
//
//    public static void main(String args[]) {
//        JFrame frame = new JFrame("Jnlp UnOfficial Guide");
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//
//        JLabel label = new JLabel();
//
//        Container content = frame.getContentPane();
//        content.add(label, BorderLayout.CENTER);
//
//        String message = "Jnlp Hello Word";
//        label.setText(message);
//
//        try {
//            basicService = (BasicService) ServiceManager.lookup("javax.jnlp.BasicService");
//        } catch (UnavailableServiceException e) {
//            System.err.println("Lookup failed: " + e);
//        }
//
//        JButton button = new JButton("http://www.google.com");
//
//        ActionListener listener = new ActionListener() {
//
//            public void actionPerformed(ActionEvent actionEvent) {
//                try {
//                    URL url = new URL(actionEvent.getActionCommand());
//                    basicService.showDocument(url);
//                } catch (MalformedURLException ignored) {
//                }
//            }
//        };
//        button.addActionListener(listener);
//        content.add(button, BorderLayout.SOUTH);
//        frame.pack();
//        frame.show();
//    }
//}