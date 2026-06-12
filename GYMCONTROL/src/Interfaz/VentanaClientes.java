package Interfaz;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JScrollPane;

import Clases.Cliente;
import Clases.Membresia;
import Util.ArchivoUtil;

public class VentanaClientes extends JFrame {

	public VentanaClientes() {

		setTitle("Registro de Clientes");
		setSize(400, 400);
		setLocationRelativeTo(null);

		JPanel panel = new JPanel();
		panel.setLayout(new GridLayout(8, 2, 5, 5));
		JLabel lblCodigo = new JLabel("Código:");
		JLabel lblNombre = new JLabel("Nombre:");
		JLabel lblCi = new JLabel("CI:");
		JLabel lblTelefono = new JLabel("Teléfono:");
		JLabel lblMembresia = new JLabel("Membresía:");

		JTextField txtCodigo = new JTextField();
		JTextField txtNombre = new JTextField();
		JTextField txtCi = new JTextField();
		JTextField txtTelefono = new JTextField();

		JComboBox<String> combo = new JComboBox<>();
		combo.addItem("Mensual");
		combo.addItem("Trimestral");
		combo.addItem("Anual");
		JLabel lblPrecio = new JLabel("Precio: Bs. 100");
		

		JButton btnGuardar = new JButton("Guardar");
		JButton btnMostrar = new JButton("Mostrar Clientes");
		JButton btnEliminar = new JButton("Eliminar Cliente");

		panel.add(lblCodigo);
		panel.add(txtCodigo);

		panel.add(lblNombre);
		panel.add(txtNombre);

		panel.add(lblCi);
		panel.add(txtCi);

		panel.add(lblTelefono);
		panel.add(txtTelefono);

		panel.add(lblMembresia);
		panel.add(combo);
		panel.add(new JLabel("Costo:"));
		panel.add(lblPrecio);

		panel.add(btnGuardar);
		panel.add(btnMostrar);
		panel.add(btnEliminar);

		add(panel);

		btnGuardar.addActionListener(e -> {
			try {
				int codigo = Integer.parseInt(txtCodigo.getText());
				String nombre = txtNombre.getText();
				String ci = txtCi.getText();
				String telefono = txtTelefono.getText();

				String tipo = combo.getSelectedItem().toString();

				Membresia membresia = new Membresia(tipo, 100);

				Cliente cliente = new Cliente(codigo, nombre, ci, telefono, membresia);

				ArchivoUtil.guardarCliente(cliente);

				JOptionPane.showMessageDialog(null, "Cliente guardado correctamente");
				txtCodigo.setText("");
				txtNombre.setText("");
				txtCi.setText("");
				txtTelefono.setText("");

			} catch (Exception ex) {
				JOptionPane.showMessageDialog(null, "Error al guardar: " + ex.getMessage());
			}
		});
		combo.addActionListener(e -> {

		    String tipo = combo.getSelectedItem().toString();

		    switch (tipo) {
		        case "Mensual":
		            lblPrecio.setText("Precio: Bs. 100");
		            break;

		        case "Trimestral":
		            lblPrecio.setText("Precio: Bs. 250");
		            break;

		        case "Anual":
		            lblPrecio.setText("Precio: Bs. 800");
		            break;
		    }
		});

		btnMostrar.addActionListener(e -> {

			JTextArea area = new JTextArea(15, 40);
			area.setText(ArchivoUtil.leerClientes());
			area.setEditable(false);

			JScrollPane scroll = new JScrollPane(area);

			JOptionPane.showMessageDialog(null, scroll, "Lista de Clientes", JOptionPane.INFORMATION_MESSAGE);
		});
		
		btnEliminar.addActionListener(e -> {

		    String codigo = JOptionPane.showInputDialog(
		            "Ingrese el código del cliente a eliminar");

		    if (codigo == null) {
		        return;
		    }

		    try {

		        int cod = Integer.parseInt(codigo.trim());

		        boolean eliminado =
		                ArchivoUtil.eliminarCliente(cod);

		        if (eliminado) {

		            JOptionPane.showMessageDialog(
		                    null,
		                    "Cliente eliminado correctamente");

		        } else {

		            JOptionPane.showMessageDialog(
		                    null,
		                    "No existe un cliente con ese código");
		        }

		    } catch (NumberFormatException ex) {

		        JOptionPane.showMessageDialog(
		                null,
		                "Código inválido");
		    }
		});
	}
}
		