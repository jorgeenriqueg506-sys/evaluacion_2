package vista;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import entidad.Colegio;
import model.ColegioModel;
import util.ValidateUtil;

public class FrmConsultaColegio extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNombre;
	private JTextField txtRuc;
	private JTextField txtDistrito;
	private JTextField txtDesde;
	private JTextField txtHasta;
	private JTable table;
	private JButton btnFiltrar;
	private JButton btnCancelar;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmConsultaColegio frame = new FrmConsultaColegio();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public FrmConsultaColegio() {

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 500);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblTitulo = new JLabel("CONSULTA DE COLEGIO");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblTitulo.setBounds(300, 10, 300, 30);
		contentPane.add(lblTitulo);

		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(20, 60, 80, 20);
		contentPane.add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setBounds(100, 60, 120, 20);
		contentPane.add(txtNombre);

		JLabel lblRuc = new JLabel("RUC");
		lblRuc.setBounds(250, 60, 50, 20);
		contentPane.add(lblRuc);

		txtRuc = new JTextField();
		txtRuc.setBounds(300, 60, 120, 20);
		contentPane.add(txtRuc);

		JLabel lblDistrito = new JLabel("Distrito");
		lblDistrito.setBounds(450, 60, 60, 20);
		contentPane.add(lblDistrito);

		txtDistrito = new JTextField();
		txtDistrito.setBounds(520, 60, 120, 20);
		contentPane.add(txtDistrito);

		JLabel lblDesde = new JLabel("Desde");
		lblDesde.setBounds(20, 100, 80, 20);
		contentPane.add(lblDesde);

		txtDesde = new JTextField();
		txtDesde.setBounds(100, 100, 120, 20);
		contentPane.add(txtDesde);

		JLabel lblHasta = new JLabel("Hasta");
		lblHasta.setBounds(250, 100, 80, 20);
		contentPane.add(lblHasta);

		txtHasta = new JTextField();
		txtHasta.setBounds(300, 100, 120, 20);
		contentPane.add(txtHasta);

		btnFiltrar = new JButton("Filtrar");
		btnFiltrar.setBounds(250, 140, 100, 25);
		btnFiltrar.addActionListener(this);
		contentPane.add(btnFiltrar);

		btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(380, 140, 100, 25);
		btnCancelar.addActionListener(this);
		contentPane.add(btnCancelar);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(20, 190, 840, 240);
		contentPane.add(scrollPane);

		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {},
			new String[] {
				"ID",
				"Nombre",
				"RUC",
				"Dirección",
				"Fecha Creación",
				"Distrito",
				"Cantidad",
				"Estado"
			}
		));

		scrollPane.setViewportView(table);
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == btnFiltrar) {
			do_btnFiltrar_actionPerformed();
		}

		if (e.getSource() == btnCancelar) {
			do_btnCancelar_actionPerformed();
		}
	}

	private void do_btnFiltrar_actionPerformed() {

		System.out.println("BOTON FILTRAR PRESIONADO");

		try {

			String nombre = txtNombre.getText();
			String ruc = txtRuc.getText();
			String distrito = txtDistrito.getText();

			String desde = txtDesde.getText().trim();
			String hasta = txtHasta.getText().trim();

			LocalDate fechaDesde = desde.isEmpty()
					? LocalDate.parse("9999-01-01")
					: LocalDate.parse(desde);

			LocalDate fechaHasta = hasta.isEmpty()
					? LocalDate.parse("9999-01-01")
					: LocalDate.parse(hasta);

			ColegioModel model = new ColegioModel();

			List<Colegio> lista = model.listaColegio(
					nombre,
					ruc,
					distrito,
					fechaDesde,
					fechaHasta);

			System.out.println("Registros encontrados: " + lista.size());

			DefaultTableModel tabla =
					(DefaultTableModel) table.getModel();

			tabla.setRowCount(0);

			for (Colegio c : lista) {

				Object fila[] = {
						c.getIdColegio(),
						c.getNombre(),
						c.getRuc(),
						c.getDireccion(),
						c.getFechaCreacion(),
						c.getDistrito(),
						c.getCantidadAlumnos(),
						c.getEstado()
				};

				tabla.addRow(fila);
			}

		} catch (Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(this,
					"Error al filtrar: " + ex.getMessage());
		}
	}

	private void do_btnCancelar_actionPerformed() {

		txtNombre.setText("");
		txtRuc.setText("");
		txtDistrito.setText("");
		txtDesde.setText("");
		txtHasta.setText("");

		DefaultTableModel model =
				(DefaultTableModel) table.getModel();

		model.setRowCount(0);
	}
}