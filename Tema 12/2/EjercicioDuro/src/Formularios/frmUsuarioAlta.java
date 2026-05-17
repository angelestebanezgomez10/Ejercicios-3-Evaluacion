package Formularios;

import Modelo.Usuario;
import Repositorio.UsuarioDAO;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class frmUsuarioAlta extends JFrame {
    private JPanel panel1;
    private JLabel lblAlta;
    private JButton ButtonGuardar;
    private JButton ButtonCerrar;
    private JLabel lblResultadoAlta;
    private JTextField textField1;
    private JTextField textField2;
    private JLabel lblUsuario;
    private JLabel lblPassword;

    public static void main(String[] args) {
        frmUsuarioAlta frm = new frmUsuarioAlta();
    }

    public frmUsuarioAlta() {
        setContentPane(panel1);
        setSize(300,200);
        setTitle("Hola mundo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        ButtonGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            String usuario = textField1.getText();
            String password = textField2.getText();
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            boolean resultado= usuarioDAO.esUsuarioCorrecto(usuario,password);

            if(resultado==true){
                lblResultadoAlta.setText("Usuario ya existe");
            }
            else{
                usuarioDAO.insertarUsuario(usuario,password);
                lblResultadoAlta.setText("Usuario creado");
            }
            }
        });


        ButtonCerrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

    }
}
