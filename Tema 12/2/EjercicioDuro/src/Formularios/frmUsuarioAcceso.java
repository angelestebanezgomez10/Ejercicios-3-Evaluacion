package Formularios;

import Modelo.Usuario;
import Repositorio.UsuarioDAO;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frmUsuarioAcceso extends JFrame {
    private JPanel panel1;
    private JButton ButtonAlta;
    private JButton ButtonEntrar;
    private JButton ButtonSalir;
    private JLabel LblAcceso;
    private JLabel LblResultado;
    private JTextField txtUsuario1;
    private JTextField txtUsuario2;
    private JLabel lblUsuario;
    private JLabel lblPassword;

    public static void main(String[] args) {
        frmUsuarioAcceso frm = new frmUsuarioAcceso();
    }

    public frmUsuarioAcceso() {
        setContentPane(panel1);
        setSize(600,200);
        setTitle("Hola mundo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        ButtonSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        ButtonEntrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = txtUsuario1.getText();
                String password = txtUsuario2.getText();
//                JOptionPane.showMessageDialog(null, "Usuario: "+ nombre + "\n" +"Password: " + password);
                UsuarioDAO objUsuarioDAO = new UsuarioDAO();
                boolean resultadoAcceso=objUsuarioDAO.esUsuarioCorrecto(nombre,password);
//                JOptionPane.showMessageDialog(null, resultadoAcceso);
                if(resultadoAcceso==true){
                    LblResultado.setText("Usuario correcto");
                }
                else{
                    LblResultado.setText("Usuario incorrecto");
                }
            }
        });

        ButtonAlta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frmUsuarioAlta ObjFrmUsuarioAlta = new frmUsuarioAlta();
                ObjFrmUsuarioAlta.setVisible(true);
            }
        });
    }
}
