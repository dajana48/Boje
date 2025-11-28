package boje;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JColorChooser;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Boje {

	private JFrame frame;
	private Color prvaBoja;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Boje window = new Boje();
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
	public Boje() {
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
		
		JButton btnNewButton_i = new JButton("Inner Color");
		btnNewButton_i.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color prvaboja = JColorChooser.showDialog(btnNewButton_i,"Izaberi boju" ,prvaBoja );
				btnNewButton_i.setBackground(prvaBoja);
			}
		});
		btnNewButton_i.setBounds(136, 57, 120, 50);
		frame.getContentPane().add(btnNewButton_i);
		
		JButton btnNewButton_1 = new JButton("Border Color");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		btnNewButton_1.setBounds(136, 143, 120, 51);
		frame.getContentPane().add(btnNewButton_1);
	}
}
