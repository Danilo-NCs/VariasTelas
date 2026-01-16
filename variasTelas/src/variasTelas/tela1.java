package variasTelas;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class tela1 {

	private JFrame frmTela;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					tela1 window = new tela1();
					window.frmTela.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public tela1() {
		initialize();
	}
	public void visivel() {
		tela1 window = new tela1();
		window.frmTela.setVisible(true);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmTela = new JFrame();
		frmTela.setTitle("Tela1");
		frmTela.setBounds(100, 100, 450, 300);
		frmTela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTela.getContentPane().setLayout(null);
		
		JButton btn1 = new JButton("Ir para tela2");
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tela2 tel = new tela2();
				tel.visivel();
				frmTela.dispose();
			}
		});
		btn1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		btn1.setBounds(144, 76, 138, 54);
		frmTela.getContentPane().add(btn1);
	}
}
