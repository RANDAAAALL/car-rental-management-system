package crms;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Cursor;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CreateAnAccountGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField FirstNameTextField = new JTextField();
	private JTextField LastNameTextField = new JTextField();
	private JTextField UsernameTextField = new JTextField();
	private JPasswordField PasswordTextField = new JPasswordField();

	public CreateAnAccountGUI() {
		setTitle("Swift Rent");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 774, 428);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel CreateAnAccountTitle_Label = new JLabel("Registration");
		CreateAnAccountTitle_Label.setFont(new Font("SansSerif", Font.BOLD, 40));
		CreateAnAccountTitle_Label.setBounds(263, 28, 234, 52);
		contentPane.add(CreateAnAccountTitle_Label);
		
		JLabel FirsName_Label = new JLabel("First name");
		FirsName_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		FirsName_Label.setBounds(88, 141, 100, 26);
		contentPane.add(FirsName_Label);
		
		JLabel LastName_Label = new JLabel("Last name");
		LastName_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		LastName_Label.setBounds(416, 141, 100, 26);
		contentPane.add(LastName_Label);
		FirstNameTextField.setFont(new Font("SansSerif", Font.BOLD, 15));
		
		FirstNameTextField.setBounds(219, 141, 133, 27);
		contentPane.add(FirstNameTextField);
		FirstNameTextField.setColumns(10);
		LastNameTextField.setFont(new Font("SansSerif", Font.BOLD, 15));
		
		LastNameTextField.setColumns(10);
		LastNameTextField.setBounds(546, 141, 133, 27);
		contentPane.add(LastNameTextField);
		
		JLabel Username_Label = new JLabel("Username");
		Username_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		Username_Label.setBounds(88, 204, 100, 26);
		contentPane.add(Username_Label);
		UsernameTextField.setFont(new Font("SansSerif", Font.BOLD, 15));
		
		UsernameTextField.setColumns(10);
		UsernameTextField.setBounds(219, 204, 460, 27);
		contentPane.add(UsernameTextField);
		
		JLabel Password_Label = new JLabel("Password");
		Password_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		Password_Label.setBounds(88, 263, 100, 26);
		contentPane.add(Password_Label);
		PasswordTextField.setFont(new Font("SansSerif", Font.BOLD, 15));
		
		PasswordTextField.setBounds(219, 263, 460, 27);
		contentPane.add(PasswordTextField);
		
		JButton SubmitButton = new JButton("Submit");
		SubmitButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		SubmitButton.setBorder(BorderFactory.createEmptyBorder());
		SubmitButton.setFocusable(false);
		
		SubmitButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == SubmitButton) {
					try {
						  if(FirstNameTextField.getText().isEmpty() ||
						  LastNameTextField.getText().isEmpty() ||
						  UsernameTextField .getText().isEmpty() ||
						  PasswordTextField.getText().isEmpty()) {
							  JOptionPane.showMessageDialog(null, "Fields must not be empty!", "Error", JOptionPane.ERROR_MESSAGE);
							  throw new Exception("Fields must not be empty!");
						  }
						  else {
							  FirstNameTextField.setText("");
							  LastNameTextField.setText("");
							  UsernameTextField.setText("");
							  PasswordTextField.setText("");
							  CarRentalSystemGUI.getUsernameAndPassword(UsernameTextField.getText(), PasswordTextField.getText());
							  System.out.println(UsernameTextField.getText() + " " + PasswordTextField.getText());
							  System.out.println("Successfully registered in!");
							  JOptionPane.showMessageDialog(null, "Sucessfully registered!", "Message", JOptionPane.INFORMATION_MESSAGE);
						  } 
						
					}catch(Exception er) {
						er.printStackTrace();
					}
				}
			}
		});
		
		
		SubmitButton.setFont(new Font("SansSerif", Font.BOLD, 16));
		SubmitButton.setBounds(88, 330, 591, 36);
		contentPane.add(SubmitButton);
		
		JLabel goBackButton = new JLabel("<");
		goBackButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == goBackButton) {
					CarRentalSystemGUI c = new CarRentalSystemGUI();
					c.setVisible(true);
					c.setLocationRelativeTo(null);
					c.setResizable(false);
					dispose();
				}
			}
		});
		goBackButton.setFont(new Font("SansSerif", Font.BOLD, 30));
		goBackButton.setBounds(44, 28, 24, 26);
		goBackButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		goBackButton.setBorder(BorderFactory.createEmptyBorder());
		goBackButton.setFocusable(false);
		contentPane.add(goBackButton);
	}
	
}
