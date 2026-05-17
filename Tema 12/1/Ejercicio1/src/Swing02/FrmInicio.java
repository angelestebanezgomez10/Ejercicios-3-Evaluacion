package Swing02;

import javax.swing.*;

public class FrmInicio extends JFrame {
    private JPanel panel1;
    private JLabel lblTexto;
    public static void main(String[] args) {
        FrmInicio frame = new FrmInicio();
    }
        public FrmInicio() {
            setContentPane(panel1);
            setTitle("Formulario de bienvenida");
            setSize(450,200);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            // Centra la ventana en la pantalla
            setLocationRelativeTo(null);
            lblTexto.setText("Hola mundo");
            setVisible(true);

    }
}
