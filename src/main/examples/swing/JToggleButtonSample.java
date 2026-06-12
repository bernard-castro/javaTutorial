package swing;

import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import javax.swing.*;

public class JToggleButtonSample extends JFrame {

    static void main(String[] args) {
        JToggleButtonSample jtb = new JToggleButtonSample();
        jtb.setLayout(new BorderLayout());

        JToggleButton tb1 = new JToggleButton();
        tb1.setText("License");
        Icon icon = jtb.createImageIconFromFile("C:\\Documents and Settings\\castrobe\\workspaceDev\\Temp\\src\\swing\\License.gif");
        tb1.setIcon(icon);
        icon = jtb.createImageIconFromFile("C:\\Documents and Settings\\castrobe\\workspaceDev\\Temp\\src\\swing\\LicenseDep.gif");
        tb1.setPressedIcon(icon);
        tb1.setSelectedIcon(icon);
        tb1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        tb1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);

        java.awt.Font font1 = new java.awt.Font("Tahoma", java.awt.Font.BOLD, 9);
        java.awt.Font font4 = new java.awt.Font("Dialog", java.awt.Font.BOLD, 9);
        java.awt.Font font5 = new java.awt.Font("SansSerif", java.awt.Font.BOLD, 9);
        java.awt.Font font6 = new java.awt.Font("Serif", java.awt.Font.BOLD, 11);
        java.awt.Font font7 = new java.awt.Font("Monospaced", java.awt.Font.BOLD, 9);
        java.awt.Font font8 = new java.awt.Font("DialogInput", java.awt.Font.BOLD, 9);
        tb1.setFont(font4);
        tb1.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        //tb1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        JToggleButton tb2 = new JToggleButton();
        String htmlTxt = "<html><center>Request<br>Header<br>Types</center></html>";
        tb2.setText(htmlTxt);
        tb2.setAlignmentY(java.awt.Component.CENTER_ALIGNMENT);
        //tb2.setText("Request Header Types Types Types Types");
        //tb2.setText("Request Header Types");
        icon = jtb.createImageIconFromFile("C:\\Documents and Settings\\castrobe\\workspaceDev\\Temp\\src\\swing\\RequestHeaderTypes.gif");
        tb2.setIcon(icon);
        icon = jtb.createImageIconFromFile("C:\\Documents and Settings\\castrobe\\workspaceDev\\Temp\\src\\swing\\RequestHeaderTypesDep.gif");
        tb2.setPressedIcon(icon);
        tb2.setSelectedIcon(icon);
        tb2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        tb2.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        tb2.setFont(font5);
        tb2.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        //tb2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
//        Dimension dimMax = tb2.getMaximumSize();
//        System.out.println("dimMax.getWidth(): " + dimMax.getWidth());
//        System.out.println("dimMax.getHeight(): " + dimMax.getHeight());
//        Dimension dimMin = tb2.getMinimumSize();
//        System.out.println("dimMin.getWidth(): " + dimMin.getWidth());
//        System.out.println("dimMin.getHeight(): " + dimMin.getHeight());

        JPanel p1 = new JPanel();
        //p1.setLayout(new BoxLayout(p1, BoxLayout.Y_AXIS));
        p1.setLayout(new GridLayout(6, 1, 0, 10));
        p1.setBackground(new Color(238, 238, 238));
        p1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        //JButton b1 = new JButton("Demand Management");
        //JButton b1 = new JButton("<html>\uc5f0\ub77d\ucc98</html>");
        //JButton b1 = new JButton("\uc5f0\ub77d\ucc98");
        String utfCode = "\uc5f0\ub77d\ucc98";
        byte[] b = utfCode.getBytes();
        String actualCharacter = null;
        actualCharacter = new String(b, StandardCharsets.UTF_16);
        JButton b1 = new JButton(actualCharacter);
        b1.setFont(font1);
        p1.add(b1);
        JToggleButton b2 = new JToggleButton("");
        //String htmlTxtTmp = "<html><center>Request<br>Header<br>Types</center></html>";
        //String htmlTxtTmp = "\u00dc\u00c4\u00fc<html>\u00dc\u00c4\u00fc<center>Request<br>Header<br>Types</center>\u00dc\u00c4\u00fc</html>\u00dc\u00c4\u00fc";
        //String htmlTxtTmp = "<html>\u00dc\u00c4\u00fc<center>Request<br>Header<br>Types</center>\u00dc\u00c4\u00fc</html>";
        String htmlTxtTmp = "<html><div><center>Request Header Types Request Header Types Request Header Types</center></div></html>";
        System.out.println(htmlTxtTmp);
        htmlTxtTmp = repositionHTMLTag(htmlTxtTmp);
        System.out.println(htmlTxtTmp);
        b2.setLabel(htmlTxtTmp);
        b2.setFont(font6);
        p1.add(b2);
        p1.add(tb1);
        p1.add(tb2);
        jtb.getContentPane().add(p1, BorderLayout.WEST);
        JPanel p2 = new JPanel();
        JButton b3 = new JButton("    Button 3    ");
        b3.setFont(font4);
        p2.add(b3);
        JButton b4 = new JButton("Button 4");
        b4.setFont(font4);
        p2.add(b4);
        JButton b5 = new JButton("Button 5");
        b5.setFont(font5);
        p2.add(b5);
        jtb.getContentPane().add(p2, BorderLayout.CENTER);
        JPanel p3 = new JPanel();
        JButton b6 = new JButton("Button 6");
        b6.setFont(font6);
        p3.add(b6);
        JButton b7 = new JButton("Button 7");
        b7.setFont(font7);
        p3.add(b7);
        JButton b8 = new JButton("Button 8");
        b8.setFont(font8);
        p3.add(b8);
        jtb.getContentPane().add(p3, BorderLayout.EAST);
        jtb.setSize(600, 600);
        jtb.setVisible(true);
    }

    private static String repositionHTMLTag(String htmlTxtTmp) {
        String returnStr = htmlTxtTmp;
        String prefix = null;
        String suffix = null;
        boolean isPLT = false;
        if (htmlTxtTmp != null && htmlTxtTmp.trim().indexOf("<HTML>") > 0) {
            isPLT = true;
            prefix = "<HTML>";
            suffix = "</HTML>";
        }
        if (htmlTxtTmp != null && htmlTxtTmp.trim().indexOf("<html>") > 0) {
            isPLT = true;
            prefix = "<html>";
            suffix = "</html>";
        }
        if (isPLT) {
            returnStr = prefix
                    + htmlTxtTmp.substring(0, htmlTxtTmp.indexOf(prefix))
                    + htmlTxtTmp.substring(htmlTxtTmp.indexOf(prefix) + 6,
                    htmlTxtTmp.indexOf(suffix))
                    + htmlTxtTmp.substring(htmlTxtTmp.indexOf(suffix) + 7)
                    + suffix;
        }
        return returnStr;
    }

    protected ImageIcon createImageIconFromFile(String path) {
        byte[] buffer = null;
        try {
            FileInputStream fis = new FileInputStream(path);
            BufferedInputStream in = new BufferedInputStream(fis);
            ByteArrayOutputStream out = new ByteArrayOutputStream(1024);
            buffer = new byte[1024];
            int n;
            while ((n = in.read(buffer)) > 0) {
                out.write(buffer, 0, n);
            }
            out.flush();
            in.close();
            fis.close();

            buffer = out.toByteArray();

        } catch (IOException ioe) {
            System.out.println(ioe.getMessage());
        }
        ImageIcon icon = new ImageIcon(buffer);
        return icon;
    }
}
