package vallegrande.edu.pe.crudestudiante.view;

import vallegrande.edu.pe.crudestudiante.controller.EstudianteController;
import vallegrande.edu.pe.crudestudiante.model.Estudiante;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EstudianteView extends JFrame {

    private JTextField txtNombre, txtEdad, txtCarrera, txtCorreo, txtTelefono, txtDireccion;
    private JTable table;
    private DefaultTableModel model;

    EstudianteController controller = new EstudianteController();

    public EstudianteView() {

        setTitle("Registro de Estudiantes");
        setSize(700,450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255,228,235));

        JLabel titulo = new JLabel("Sistema de Registro de Estudiantes", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(200,50,120));

        JPanel formulario = new JPanel(new GridLayout(7,2,10,10));
        formulario.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        formulario.setBackground(new Color(255,200,220));

        formulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        formulario.add(txtNombre);

        formulario.add(new JLabel("Edad:"));
        txtEdad = new JTextField();
        formulario.add(txtEdad);

        formulario.add(new JLabel("Carrera:"));
        txtCarrera = new JTextField();
        formulario.add(txtCarrera);

        formulario.add(new JLabel("Correo:"));
        txtCorreo = new JTextField();
        formulario.add(txtCorreo);

        formulario.add(new JLabel("Telefono:"));
        txtTelefono = new JTextField();
        formulario.add(txtTelefono);

        formulario.add(new JLabel("Direccion:"));
        txtDireccion = new JTextField();
        formulario.add(txtDireccion);

        JButton btnIngresar = new JButton("Agregar Estudiante");
        btnIngresar.setBackground(new Color(255,105,180));
        btnIngresar.setForeground(Color.WHITE);

        formulario.add(new JLabel(""));
        formulario.add(btnIngresar);

        panel.add(formulario, BorderLayout.CENTER);

        model = new DefaultTableModel();
        model.addColumn("Nombre");
        model.addColumn("Edad");
        model.addColumn("Carrera");
        model.addColumn("Correo");
        model.addColumn("Telefono");
        model.addColumn("Direccion");

        table = new JTable(model);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(600,150));

        panel.add(scroll, BorderLayout.SOUTH);

        btnIngresar.addActionListener(e -> agregarEstudiante());

        add(panel);
    }

    private void agregarEstudiante(){

        String nombre = txtNombre.getText();
        int edad = Integer.parseInt(txtEdad.getText());
        String carrera = txtCarrera.getText();
        String correo = txtCorreo.getText();
        String telefono = txtTelefono.getText();
        String direccion = txtDireccion.getText();

        controller.agregarEstudiante(nombre, edad, carrera, correo, telefono, direccion);

        model.setRowCount(0);

        for(Estudiante es: controller.listar()) {
            model.addRow(new Object[]{
                    es.getNombre(),
                    es.getEdad(),
                    es.getCarrera(),
                    es.getCorreo(),
                    es.getTelefono(),
                    es.getDireccion()
            });
        }

        txtNombre.setText("");
        txtEdad.setText("");
        txtCarrera.setText("");
        txtCorreo.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");
    }

    public static void main(String[] args) {
        new EstudianteView().setVisible(true);
    }
}