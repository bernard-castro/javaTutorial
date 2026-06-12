package components;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.*;

public class JComboBoxTextFieldExample extends JFrame implements ItemListener, ActionListener {

    JTextField jtf1;
    JTextField jtf2;

    JComboBoxTextFieldExample() {
        // Get content pane
        Container contentPane = this.getContentPane();
        contentPane.setLayout(new FlowLayout());

        // Create a combo box and add it
        JComboBox jc = new JComboBox();
        jc.addItem("javalogo");
        jc.addItem("hatter");
        jc.addItem("rabbit2");
        jc.addItem("juggler.sm");
        jc.addItemListener(this);
        jc.addActionListener(this);
        jc.addMouseListener(new MyMouseListener());
        contentPane.add(jc);

        // Create label
        jtf1 = new JTextField(15);
        jtf1.addFocusListener(new MyFocusListener());
        jtf1.addMouseListener(new MyMouseListener());
        contentPane.add(jtf1);

        // Create label
        jtf2 = new JTextField(15);
        jtf2.setText("Hello");
        jtf2.addFocusListener(new MyFocusListener());
        jtf2.addMouseListener(new MyMouseListener());
        contentPane.add(jtf2);

        this.setSize(500, 200);
        this.setVisible(true);
    }

    static void main(String[] args) {
        JComboBoxTextFieldExample f = new JComboBoxTextFieldExample();
    }

    public void itemStateChanged(ItemEvent ie) {
        jtf1.setText((String) ie.getItem());
        //((JComboBox) ie.getSource()).setEditable(false);
        //((JComboBox) ie.getSource()).setEnabled(false);
        //((JComboBox) ie.getSource()).setFocusable(false);
        //((JComboBox) ie.getSource()).setPopupVisible(false);
        //((JComboBox) ie.getSource()).setVisible(false);
        //((JComboBox) ie.getSource()).setLightWeightPopupEnabled(false);
        ((JComboBox) ie.getSource()).setFocusable(false);
    }

    public void actionPerformed(ActionEvent e) {
//	    jtf1.setText("Action");
//	    jtf2.setText("Action");
    }
}
