import javax.swing.*;

public class MiVentana extends JFrame{
    private JPanel contentPane;
    private MiBoton boton1;

    public MiVentana() {
        contentPane = new JPanel();
        //setContentPane(contentPane);

        setContentPane(contentPane);
        setTitle("Prueba BotonRedondo");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(300,200);
        setLocationRelativeTo(null);

        boton1=new MiBoton("Presioname");
        boton1.setText("Presioname");
        boton1.setRadius(30);
        boton1.addActionListener(e -> JOptionPane.showMessageDialog(null,"Botón presionado"));

        contentPane.add(boton1);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MiVentana().setVisible(true));
    }
}
