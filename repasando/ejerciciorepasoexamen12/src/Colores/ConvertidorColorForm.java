package Colores;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConvertidorColorForm extends JFrame {
    private JPanel panel1;
    private JRadioButton rojoRadioButton;
    private JRadioButton azulRadioButton;
    private JRadioButton verdeRadioButton;
    private JButton convertirButton;
    private JButton salirButton;

    public static void main(String[] args) {
        ConvertidorColorForm convertidorColorForm = new ConvertidorColorForm();

    }
    public ConvertidorColorForm() {
        setContentPane(panel1);
        setSize(400, 400);
        setTitle("Formulario");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        salirButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }
}
