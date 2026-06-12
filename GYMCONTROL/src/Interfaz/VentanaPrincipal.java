package Interfaz;

import java.awt.BorderLayout;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import Util.ArchivoUtil;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;

public class VentanaPrincipal extends JFrame {

	public VentanaPrincipal() {

		setTitle("GymControl");
		setSize(500, 300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		JPanel panel = new JPanel();

		JLabel titulo = new JLabel("SISTEMA DE GIMNASIO ");

		JButton btnClientes = new JButton("Clientes");
		JButton btnSalir = new JButton("Salir");
		JButton btnMostrar = new JButton("Mostrar Clientes");
		panel.add(titulo);
		panel.add(btnClientes);
		panel.add(btnSalir);
		panel.add(btnMostrar);
		add(panel, BorderLayout.CENTER);

		btnClientes.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaClientes vc = new VentanaClientes();
				vc.setVisible(true);
			}
		});

		btnMostrar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {

				JTextArea area = new JTextArea(15, 40);
				area.setText(ArchivoUtil.leerClientes());
				area.setEditable(false);

				JScrollPane scroll = new JScrollPane(area);

				JOptionPane.showMessageDialog(null, scroll, "Lista de Clientes", JOptionPane.INFORMATION_MESSAGE);
			}
		});

		btnSalir.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
	}
}
