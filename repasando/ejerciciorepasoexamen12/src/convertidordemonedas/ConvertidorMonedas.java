package convertidordemonedas;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static java.lang.Integer.parseInt;

public class ConvertidorMonedas extends JFrame {
    private JPanel panel1;
    private JButton obtenerButton;
    private JButton salirButton;
    private JComboBox comboBox1;
    private JTextField TextoCajaDelImporte;
    private JLabel ImporteLabel;
    private JLabel EurosLabel;
    private JLabel SalidaLabel;

    public static void main(String[] args) {
        ConvertidorMonedas frm= new ConvertidorMonedas();

    }
    public ConvertidorMonedas() {

        setContentPane(panel1);
        setSize(600,400);
        setTitle("Formulario");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        String[] array={"Yenes","Dolares", "Francos"};
        for(String s:array){
            comboBox1.addItem(s);
        }



        setVisible(true);

        salirButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        obtenerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            String valor=comboBox1.getSelectedItem().toString();
            if(valor.equals("Yenes")){
                int valor2 = parseInt(TextoCajaDelImporte.getText());
                int resultado= valor2*100;
                SalidaLabel.setText(String.valueOf(resultado));

            }else if(valor.equals("Dolares")){
                int valor2 = parseInt(TextoCajaDelImporte.getText());
                int resultado= valor2*120;
                SalidaLabel.setText(String.valueOf(resultado));

            }else if(valor.equals("Francos")){
                int valor2 = parseInt(TextoCajaDelImporte.getText());
                int resultado= valor2*110;
                SalidaLabel.setText(String.valueOf(resultado));

            }
            }
        });
    }
}


