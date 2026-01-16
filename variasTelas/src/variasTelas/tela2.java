package variasTelas;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class tela2 {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					tela2 window = new tela2();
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
	public tela2() {
		initialize();
	}
	public void visivel() {
		tela2 window = new tela2();
		window.frame.setVisible(true);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JButton btn2 = new JButton("Voltar para tela1");
		btn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tela1 tel = new tela1();
				tel.visivel();
				frame.dispose();
			}
		});
		btn2.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		btn2.setBounds(122, 90, 170, 51);
		frame.getContentPane().add(btn2);
	}

}
