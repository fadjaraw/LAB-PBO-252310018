package quiz2;

import java.awt.EventQueue;
import java.util.Random;
import javax.swing.JOptionPane;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class suwit extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private int angkaSkorGw = 0;
	private int angkaSkorCmp = 0;
	private JLabel skorgw;
	private JLabel skorcmp;
	private JLabel pilihanplyr;
	private JLabel pilihancmp;
	
	private final String[] opsi = {"batu", "gunting", "kertas"};
	private final Random acak = new Random();
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					suwit frame = new suwit();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public suwit() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel skor = new JLabel("SKOR");
		skor.setFont(new Font("Tahoma", Font.PLAIN, 14));
		skor.setBounds(201, 10, 44, 12);
		contentPane.add(skor);
		
		skorgw = new JLabel("0");
		skorgw.setHorizontalAlignment(SwingConstants.CENTER);
		skorgw.setFont(new Font("Tahoma", Font.PLAIN, 14));
		skorgw.setBounds(145, 31, 28, 12);
		contentPane.add(skorgw);
		
		skorcmp = new JLabel("0");
		skorcmp.setHorizontalAlignment(SwingConstants.CENTER);
		skorcmp.setFont(new Font("Tahoma", Font.PLAIN, 12));
		skorcmp.setBounds(255, 33, 26, 11);
		contentPane.add(skorcmp);
		
		JLabel strip = new JLabel("-");
		strip.setHorizontalAlignment(SwingConstants.CENTER);
		strip.setFont(new Font("Tahoma", Font.PLAIN, 12));
		strip.setBounds(211, 24, 17, 28);
		contentPane.add(strip);
		
		JLabel pylr = new JLabel("PLAYER");
		pylr.setHorizontalAlignment(SwingConstants.CENTER);
		pylr.setFont(new Font("Tahoma", Font.PLAIN, 14));
		pylr.setBounds(37, 50, 62, 12);
		contentPane.add(pylr);
		
		JLabel cmp = new JLabel("COMPUTER");
		cmp.setHorizontalAlignment(SwingConstants.CENTER);
		cmp.setFont(new Font("Tahoma", Font.PLAIN, 14));
		cmp.setBounds(329, 48, 74, 17);
		contentPane.add(cmp);
		
		JButton btnBatu = new JButton("BATU");
		btnBatu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				mainkan("batu");
			}
		});
		btnBatu.setBounds(24, 87, 84, 20);
		contentPane.add(btnBatu);
		
		JButton btnGunting = new JButton("GUNTING");
		btnGunting.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mainkan("gunting");
			}
		});
		btnGunting.setBounds(24, 129, 84, 20);
		contentPane.add(btnGunting);
		
		JButton btnKertas = new JButton("KERTAS");
		btnKertas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mainkan("kertas");
			}
		});
		btnKertas.setBounds(26, 170, 84, 20);
		contentPane.add(btnKertas);
		
		pilihanplyr = new JLabel("");
		pilihanplyr.setHorizontalAlignment(SwingConstants.CENTER);
		pilihanplyr.setFont(new Font("Tahoma", Font.PLAIN, 12));
		pilihanplyr.setBounds(128, 133, 62, 20);
		contentPane.add(pilihanplyr);
		
		pilihancmp = new JLabel("");
		pilihancmp.setHorizontalAlignment(SwingConstants.CENTER);
		pilihancmp.setFont(new Font("Tahoma", Font.PLAIN, 12));
		pilihancmp.setBounds(260, 131, 62, 18);
		contentPane.add(pilihancmp);

	}
	
	private void mainkan(String pilihanpyr) {
		String pilihankmp = opsi[acak.nextInt(opsi.length)];

		pilihanplyr.setText(pilihanpyr);
		pilihancmp.setText(pilihankmp);

		if (pilihanpyr.equals(pilihankmp)) {
			JOptionPane.showMessageDialog(this, "DRAW");
			return;
		}

		if ((pilihanpyr.equals("batu") && pilihankmp.equals("gunting")) ||
			(pilihanpyr.equals("gunting") && pilihankmp.equals("kertas")) ||
			(pilihanpyr.equals("kertas") && pilihankmp.equals("batu"))) {
			angkaSkorGw++;
			skorgw.setText(String.valueOf(angkaSkorGw));
			JOptionPane.showMessageDialog(this, "PLAYER WINS");
		} else {
			angkaSkorCmp++;
			skorcmp.setText(String.valueOf(angkaSkorCmp));
			JOptionPane.showMessageDialog(this, "COMPUTER WINS");
		}
	}
}
