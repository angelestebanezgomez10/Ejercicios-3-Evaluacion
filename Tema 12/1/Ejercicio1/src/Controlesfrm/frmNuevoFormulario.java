package Controlesfrm;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frmNuevoFormulario extends JFrame {
    private JPanel panel1;
    private JButton btnCerrar;
    private JLabel lblTexto;

    public frmNuevoFormulario() {
        setContentPane(panel1);
        setSize(300,200);
        setTitle("Ventana nueva del formulario");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        btnCerrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //el dispose cierra el formulario, el system.exit(0) la aplicacion
                dispose();
            }
        });
    }
}
