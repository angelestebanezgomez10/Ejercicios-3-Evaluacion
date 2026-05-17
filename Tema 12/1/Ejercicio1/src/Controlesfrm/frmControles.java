package Controlesfrm;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frmControles extends JFrame {
    private JPanel panel1;
    private JCheckBox chkSeleccionar;
    private JButton btnAccion;
    private JButton btnSalir;
    private JRadioButton rbutton1;
    private JRadioButton rbutton2;
    private JRadioButton rbutton3;
    private JComboBox cmbCapitales;
    private JButton btnVentana;

    public static void main(String[] args) {
        frmControles frm = new frmControles();
    }

    public frmControles() {
        setContentPane(panel1);
        setSize(600,200);
        setTitle("Hola mundo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        //Radio  Button
        //Agrupa radio button
        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(rbutton1);
        buttonGroup.add(rbutton2);
        buttonGroup.add(rbutton3);

        rbutton1.setActionCommand("MADRID");
        rbutton2.setActionCommand("BARCELONA");
        rbutton3.setActionCommand("VALENCIA");
        //Radio Button

        //Combo Box
        String[]array={"Madrid", "Barcelona", "Valencia"};
        for(String Obj:array){
            cmbCapitales.addItem(Obj);
        }
        //Combo Box

        //Ventana

        setVisible(true);
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        btnAccion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Accion para checkbox
//                boolean resultSelecionar = chkSeleccionar.isSelected();
//                JOptionPane.showMessageDialog(null,"Estado: " + resultSelecionar, "Estado del formulario", JOptionPane.INFORMATION_MESSAGE);
                //Accion para radio button
//                String resultRadioButton =buttonGroup.getSelection().getActionCommand();
//                JOptionPane.showMessageDialog(null,resultRadioButton);
                //Accion para comboBox
                String valor =cmbCapitales.getSelectedItem().toString();
                int indice =cmbCapitales.getSelectedIndex();
                JOptionPane.showMessageDialog(null,indice + " - " + valor);
            }
        });
        btnVentana.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frmNuevoFormulario objFrmNuevoFormulario = new frmNuevoFormulario();
                objFrmNuevoFormulario.setVisible(true);
            }
        });
    }
}
