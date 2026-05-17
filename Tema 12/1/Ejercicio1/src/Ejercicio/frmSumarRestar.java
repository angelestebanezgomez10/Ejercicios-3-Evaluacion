package Ejercicio;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frmSumarRestar extends JFrame {
    private JPanel panel1;
    private JRadioButton rbuttonSumar;
    private JRadioButton rbuttonRestar;
    private JTextField textField1;
    private JTextField textField2;
    private JButton ButtonGenerar;
    private JButton ButtonSalir;
    private JLabel lblResultado;

    public static void main(String[] args) {
        frmSumarRestar frm = new frmSumarRestar();
    }

    public frmSumarRestar() {
        setContentPane(panel1);
        setSize(600,200);
        setTitle("Hola mundo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(rbuttonSumar);
        buttonGroup.add(rbuttonRestar);

        rbuttonSumar.setActionCommand("Sumar");
        rbuttonRestar.setActionCommand("Restar");

        ButtonSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        ButtonGenerar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int valor=0;
                String ValorRadioButton=buttonGroup.getSelection().getActionCommand();
                if(ValorRadioButton.equals("Sumar")){
                    valor=Integer.parseInt(textField1.getText()) +  Integer.parseInt(textField2.getText());
                }
                else if(ValorRadioButton.equals("Restar")){
                    valor=Integer.parseInt(textField1.getText()) -  Integer.parseInt(textField2.getText());
                }
                lblResultado.setText("El resultado es : " + String.valueOf(valor));
            }
        });
    }
}
