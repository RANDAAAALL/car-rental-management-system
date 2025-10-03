package crms;

import java.awt.Cursor;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CarRentalSystemGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPasswordField PasswordTextField;
	private JTextField UsernameTextField;
	 static String u;
	 static String p;
	JButton LoginButton = new JButton("Login");

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CarRentalSystemGUI frame = new CarRentalSystemGUI();
					frame.setLocationRelativeTo(null);
					frame.setResizable(false);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public CarRentalSystemGUI() {
		setTitle("Car Rental Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 667, 431);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel Title_Label = new JLabel("Car Rental System");
		Title_Label.setFont(new Font("SansSerif", Font.BOLD, 30));
		Title_Label.setBounds(192, 31, 269, 36);
		contentPane.add(Title_Label);
		
		JLabel Username_Label = new JLabel("Username");
		Username_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		Username_Label.setBounds(162, 138, 96, 26);
		contentPane.add(Username_Label);
		
		JLabel Password_Label = new JLabel("Password");
		Password_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		Password_Label.setBounds(162, 211, 96, 26);
		contentPane.add(Password_Label);
		
		UsernameTextField = new JTextField();
		UsernameTextField.setBounds(293, 142, 208, 27);
		contentPane.add(UsernameTextField);
		UsernameTextField.setColumns(10);
		
		PasswordTextField = new JPasswordField();
		PasswordTextField.setBounds(293, 215, 208, 27);
		contentPane.add(PasswordTextField);
		
		LoginButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		LoginButton.setBorder(BorderFactory.createEmptyBorder());
		LoginButton.setFocusable(false);
		LoginButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == LoginButton) {
					try {
						if(UsernameTextField.getText().isEmpty() || PasswordTextField.getText().isEmpty()) {
							JOptionPane.showMessageDialog(null, "Fields must not be empty!", "Error", JOptionPane.ERROR_MESSAGE);
						    throw new Exception("Fields must not be empty!");
						}
						else {
							
							if(UsernameTextField.getText().equals("admin") && PasswordTextField.getText().equals("123")) {
								
								System.out.println("Successfully logged in!");
								JOptionPane.showMessageDialog(null, "Sucessfully logged in!", "Message", JOptionPane.INFORMATION_MESSAGE);
								UsernameTextField.setText("");
								PasswordTextField.setText("");
								ManageGUI w = new ManageGUI();
								w.setVisible(true);
								w.setLocationRelativeTo(null);
								w.setResizable(false);
								dispose();
							}
						}
						
					}catch(Exception err) {
						err.printStackTrace();
					}
				}
			}
		});
		LoginButton.setFont(new Font("SansSerif", Font.BOLD, 16));
		LoginButton.setBounds(162, 275, 339, 36);
		contentPane.add(LoginButton);
		
		JLabel CreateAnAccount_Label = new JLabel("Create an account");
		CreateAnAccount_Label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		CreateAnAccount_Label.setBorder(BorderFactory.createEmptyBorder());
		CreateAnAccount_Label.setFocusable(false);
		CreateAnAccount_Label.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() ==CreateAnAccount_Label) {
					CreateAnAccountGUI c = new CreateAnAccountGUI();
					c.setLocationRelativeTo(null);
					c.setResizable(false);
					c.setVisible(true);
					dispose();
				}
			}
		});
		CreateAnAccount_Label.setFont(new Font("SansSerif", Font.BOLD, 15));
		CreateAnAccount_Label.setBounds(265, 329, 145, 20);
		contentPane.add(CreateAnAccount_Label);
	}
	
	public static void getUsernameAndPassword(String username, String password) {
		System.out.println(username + " "+ password);
		u += username;
		p += password;
	}
}
