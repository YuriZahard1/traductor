package traductor;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;

public class Traductor {

	private JFrame frame;
	private JTextField txtEsp;
	private JTextField txtEng;

	HashMap<String, String> diccionario = new HashMap<>();
	private JTextField txtBuscar;
	private JTextField txtBorrar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Traductor window = new Traductor();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Traductor() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblPalabra = new JLabel("Palabra:");
		lblPalabra.setBounds(12, 23, 60, 17);
		frame.getContentPane().add(lblPalabra);

		txtEsp = new JTextField();
		txtEsp.setBounds(84, 21, 114, 21);
		frame.getContentPane().add(txtEsp);
		txtEsp.setColumns(10);

		JLabel lblTraduccin = new JLabel("Traducción:");
		lblTraduccin.setBounds(12, 52, 75, 17);
		frame.getContentPane().add(lblTraduccin);

		txtEng = new JTextField();
		txtEng.setBounds(84, 50, 114, 21);
		frame.getContentPane().add(txtEng);
		txtEng.setColumns(10);



		JTextArea txtrPalabras = new JTextArea();
		txtrPalabras.setBounds(308, 0, 130, 164);
		frame.getContentPane().add(txtrPalabras);

		JLabel lblPalabraB = new JLabel("Palabra:");
		lblPalabraB.setBounds(12, 183, 60, 17);
		frame.getContentPane().add(lblPalabraB);

		JLabel lblLaPalabraEs = new JLabel("La palabra es:");
		lblLaPalabraEs.setBounds(12, 243, 169, 17);
		frame.getContentPane().add(lblLaPalabraEs);

		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String buscar = txtBuscar.getText();
				lblLaPalabraEs.setText("La palabra es: " + diccionario.get(buscar));
			}
		});
		btnBuscar.setBounds(12, 212, 105, 27);
		frame.getContentPane().add(btnBuscar);

		JLabel lblTienes = new JLabel("");
		lblTienes.setBounds(223, 176, 215, 17);
		frame.getContentPane().add(lblTienes);
		
		JLabel lblPalabraBorra = new JLabel("Palabra:");
		lblPalabraBorra.setBounds(267, 204, 60, 17);
		frame.getContentPane().add(lblPalabraBorra);
		
		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				diccionario.put(txtEsp.getText(), txtEng.getText());
				txtrPalabras.setText("");
				for(String d:diccionario.keySet()) {
				txtrPalabras.setText(txtrPalabras.getText()+d+":"+diccionario.get(d)+"\n");
				}
				lblTienes.setText("Tienes actualmente: "+diccionario.size()+ " palabras");
				
			}
		});
		btnGuardar.setBounds(36, 83, 105, 27);
		frame.getContentPane().add(btnGuardar);

		JButton btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				diccionario.remove(txtBorrar.getText());
				txtrPalabras.setText("");
				for(String d:diccionario.keySet()) {
				txtrPalabras.setText(txtrPalabras.getText()+d+":"+diccionario.get(d)+"\n");
				}
				lblTienes.setText("Tienes actualmente: "+diccionario.size()+" palabras");
				
			}
		});
		btnBorrar.setBounds(308, 238, 105, 27);
		frame.getContentPane().add(btnBorrar);

		txtBuscar = new JTextField();
		txtBuscar.setBounds(67, 181, 114, 21);
		frame.getContentPane().add(txtBuscar);
		txtBuscar.setColumns(10);
		
		txtBorrar = new JTextField();
		txtBorrar.setBounds(328, 204, 114, 21);
		frame.getContentPane().add(txtBorrar);
		txtBorrar.setColumns(10);
		
		
	}
}
