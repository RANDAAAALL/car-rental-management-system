package crms;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.JTabbedPane;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import com.toedter.calendar.JDateChooser;

public class ManageGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField CarRegistrationNumbertTextField;
	private JTextField MakeTextField;
	private JTextField ModelTextField;
	JComboBox AvailabilityComboBox;
	JComboBox RentalAvailabilityComboBox = new JComboBox();
	
	JButton CarReigstration_AddButton = new JButton("Add");
	JButton CarRegistration_UpdateButton = new JButton("Update");
	JButton CarRegistration_DeleteButton = new JButton("Delete");
	JButton CustomerRegistration_AddButton = new JButton("Add");
	JButton CustomerRegistration_UpdateButton = new JButton("Update");
	JButton CustomerRegistration_DeleteButton = new JButton("Delete");
	JButton RentalAvailability_AddButton = new JButton("Add");
	JButton CarRegistrationButton = new JButton("Car Reg");
	JButton CustomerRegistrationButton = new JButton("Customer Reg");
	JButton RentACarButton = new JButton("Car Rent");
	JButton manageGUI_LogoutButton = new JButton("< Logout");
	
	DefaultTableModel t;
	DefaultTableModel r;
	DefaultTableModel s;
	private JTable table = new JTable(t);
	JTableHeader theader = table.getTableHeader();
	JScrollPane scrollPane = new JScrollPane();
	private JTextField CustomerIDTextField_1;
	private JTextField CustomerNameTextField_1;
	private JTextField AddressTextField;
	private JTextField MobileNumberTextField;
	private JTable CustomerTable = new JTable(r);
	JTableHeader theader_2 = CustomerTable.getTableHeader();
	
	private JTable RentalAvailability_Table = new JTable(s);
	JTableHeader theader_3 = RentalAvailability_Table.getTableHeader();
	SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
	private JTextField RentalAvailability_CustomerIDTextField;
	private JTextField RentalAvailability_CustomerNameTextField = new JTextField();
	private JTextField RentalAvailability_RentalFeeTextField;
	JDateChooser RentalAvailability_DateChooser = new JDateChooser();
	JDateChooser RentalAvailability_DueDateChooser = new JDateChooser();
	
	JButton buttons[] = {CarReigstration_AddButton,CarRegistration_UpdateButton,CustomerRegistrationButton,CarRegistration_DeleteButton,CustomerRegistration_AddButton,
									CustomerRegistration_UpdateButton,CustomerRegistration_DeleteButton,RentalAvailability_AddButton,CarRegistrationButton
									,RentACarButton,manageGUI_LogoutButton};
	
	public ManageGUI() {
		setTitle("Swift Rent");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 803, 609);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(195, -25, 594, 607);
		contentPane.add(tabbedPane);
		
		JPanel CarReigstrationPanel = new JPanel();
		CarReigstrationPanel.setBackground(new Color(192, 192, 192));
		tabbedPane.addTab("New tab", null, CarReigstrationPanel, null);
		CarReigstrationPanel.setLayout(null);
		
		JLabel CarRegistration_Title = new JLabel("Car Registration");
		CarRegistration_Title.setFont(new Font("SansSerif", Font.BOLD, 30));
		CarRegistration_Title.setBounds(181, 21, 237, 44);
		CarReigstrationPanel.add(CarRegistration_Title);
		

		scrollPane.setBounds(59, 337, 486, 233);
		CarReigstrationPanel.add(scrollPane);
		
		JLabel CarRegistrationNo_Label = new JLabel("Car Registration No.");
		CarRegistrationNo_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		CarRegistrationNo_Label.setBounds(87, 111, 193, 26);
		CarReigstrationPanel.add(CarRegistrationNo_Label);
		
		CarRegistrationNumbertTextField = new JTextField();
		CarRegistrationNumbertTextField.setFont(new Font("SansSerif", Font.BOLD, 15));
		CarRegistrationNumbertTextField.setBounds(301, 111, 209, 27);
		CarReigstrationPanel.add(CarRegistrationNumbertTextField);
		CarRegistrationNumbertTextField.setColumns(10);
		
		JLabel Make_Label = new JLabel("Make");
		Make_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		Make_Label.setBounds(87, 169, 57, 26);
		CarReigstrationPanel.add(Make_Label);
		
		MakeTextField = new JTextField();
		MakeTextField.setFont(new Font("SansSerif", Font.BOLD, 15));
		MakeTextField.setColumns(10);
		MakeTextField.setBounds(154, 171, 133, 27);
		CarReigstrationPanel.add(MakeTextField);
		
		JLabel Model_Label = new JLabel("Model");
		Model_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		Model_Label.setBounds(307, 171, 65, 26);
		CarReigstrationPanel.add(Model_Label);
		
		ModelTextField = new JTextField();
		ModelTextField.setFont(new Font("SansSerif", Font.BOLD, 15));
		ModelTextField.setColumns(10);
		ModelTextField.setBounds(377, 171, 133, 27);
		CarReigstrationPanel.add(ModelTextField);
		
		JLabel Available_Label = new JLabel("Available");
		Available_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		Available_Label.setBounds(87, 219, 88, 26);
		CarReigstrationPanel.add(Available_Label);
		
		AvailabilityComboBox = new JComboBox();
		AvailabilityComboBox.setFont(new Font("SansSerif", Font.BOLD, 15));
		AvailabilityComboBox.setModel(new DefaultComboBoxModel(new String[] {"Yes", "No"}));
		AvailabilityComboBox.setBounds(195, 219, 315, 27);
		CarReigstrationPanel.add(AvailabilityComboBox);
		
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == table) {
						int selectedRow = table.getSelectedRow();
						if(selectedRow >= 0) {
							CarRegistrationNumbertTextField.setText(table.getModel().getValueAt(selectedRow, 0).toString());
							MakeTextField.setText(table.getModel().getValueAt(selectedRow, 1).toString());
							ModelTextField.setText( table.getModel().getValueAt(selectedRow, 2).toString());
							AvailabilityComboBox.setSelectedItem(table.getModel().getValueAt(selectedRow, 3).toString());
						}
				}
			}
		});
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"CarRegNo", "Make", "Model", "Available"
			}
		));
		
		theader.setFont(new Font("SansSerif", Font.BOLD, 15));
		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(JLabel.CENTER);
		for (int i = 0; i < table.getColumnCount(); i++){
			table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
		}
		scrollPane.setViewportView(table);

		CarReigstration_AddButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == CarReigstration_AddButton) {
					try {
						if(CarRegistrationNumbertTextField.getText().isEmpty() || MakeTextField.getText().isEmpty() ||
							ModelTextField.getText().isEmpty() || AvailabilityComboBox.getSelectedItem() == null) {
							throw new Exception("Text fields must be empty!");
						}
						else {
							t = (DefaultTableModel)table.getModel();
							t.addRow(new Object[] {
									CarRegistrationNumbertTextField.getText(),
									MakeTextField.getText(),
									ModelTextField.getText(),
									AvailabilityComboBox.getSelectedItem()					
							});
							
							if(AvailabilityComboBox.getSelectedItem().equals("Yes")) {
								DefaultComboBoxModel<String> model = (DefaultComboBoxModel<String>)RentalAvailabilityComboBox.getModel();
								model.addElement(CarRegistrationNumbertTextField.getText());								
							}
							CarRegistrationClearFields();
						}
						
					}catch(Exception err) {
						err.printStackTrace();
					}
				}
			}
		});
		CarReigstration_AddButton.setFont(new Font("SansSerif", Font.BOLD, 16));
		CarReigstration_AddButton.setBounds(106, 278, 98, 27);
		CarReigstrationPanel.add(CarReigstration_AddButton);
		CarRegistration_UpdateButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == CarRegistration_UpdateButton) {
					try {
						int selectedRow = table.getSelectedRow();
						if(selectedRow >= 0) {
							
							
							if(CarRegistrationNumbertTextField.getText().isEmpty() || MakeTextField.getText().isEmpty() ||
								ModelTextField.getText().isEmpty() || AvailabilityComboBox.getSelectedItem() == null) {
									throw new Exception("Text fields must be empty!");
								}
							else {
								t.setValueAt(CarRegistrationNumbertTextField.getText(), selectedRow, 0);
								t.setValueAt(MakeTextField.getText(), selectedRow, 1);
								t.setValueAt(ModelTextField.getText(), selectedRow, 2);
								t.setValueAt((String)AvailabilityComboBox.getSelectedItem(), selectedRow, 3);
								CarRegistrationClearFields();							
							}
							
							
						}
						else {
							throw new Exception("Please select a row to update!");
						}
					}catch(Exception err) {
						err.printStackTrace();
					}
				}
			}
		});
		
		CarRegistration_UpdateButton.setFont(new Font("SansSerif", Font.BOLD, 16));
		CarRegistration_UpdateButton.setBounds(256, 278, 98, 27);
		CarReigstrationPanel.add(CarRegistration_UpdateButton);
		CarRegistration_DeleteButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == CarRegistration_DeleteButton) {
					try {
						if(table.getSelectedRow() >= 0) {
							t.removeRow(table.getSelectedRow());	
							CarRegistrationClearFields();
						}
						else {
							throw new Exception("Please select a row to delete!");
						}
					}
					catch(Exception err) {
						err.printStackTrace();
					}
				}
			}
		});
		
		CarRegistration_DeleteButton.setFont(new Font("SansSerif", Font.BOLD, 16));
		CarRegistration_DeleteButton.setBounds(397, 278, 98, 27);
		CarReigstrationPanel.add(CarRegistration_DeleteButton);
		
		JPanel CustomerPanel_1 = new JPanel();
		CustomerPanel_1.setBackground(new Color(192, 192, 192));
		tabbedPane.addTab("New tab", null, CustomerPanel_1, null);
		CustomerPanel_1.setLayout(null);
		
		JLabel CarRegistration_Title_1 = new JLabel("Customer Registration");
		CarRegistration_Title_1.setFont(new Font("SansSerif", Font.BOLD, 30));
		CarRegistration_Title_1.setBounds(150, 27, 329, 44);
		CustomerPanel_1.add(CarRegistration_Title_1);
		
		JLabel CustomerID_Label_1 = new JLabel("Customer ID");
		CustomerID_Label_1.setFont(new Font("SansSerif", Font.BOLD, 20));
		CustomerID_Label_1.setBounds(82, 115, 124, 26);
		CustomerPanel_1.add(CustomerID_Label_1);
		
		JLabel CustomerName_Label_1 = new JLabel("Customer Name");
		CustomerName_Label_1.setFont(new Font("SansSerif", Font.BOLD, 20));
		CustomerName_Label_1.setBounds(49, 163, 157, 26);
		CustomerPanel_1.add(CustomerName_Label_1);
		
		JLabel Address_Label = new JLabel("Address");
		Address_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		Address_Label.setBounds(49, 219, 79, 26);
		CustomerPanel_1.add(Address_Label);
		
		JLabel MobileNumber_Label = new JLabel("Mobile No.");
		MobileNumber_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		MobileNumber_Label.setBounds(300, 221, 109, 26);
		CustomerPanel_1.add(MobileNumber_Label);
		

		
		AddressTextField = new JTextField();
		AddressTextField.setFont(new Font("SansSerif", Font.BOLD, 15));
		AddressTextField.setColumns(10);
		AddressTextField.setBounds(142, 221, 129, 27);
		CustomerPanel_1.add(AddressTextField);
		
		MobileNumberTextField = new JTextField();
		MobileNumberTextField.setFont(new Font("SansSerif", Font.BOLD, 15));
		MobileNumberTextField.setColumns(10);
		MobileNumberTextField.setBounds(419, 221, 129, 27);
		CustomerPanel_1.add(MobileNumberTextField);
		
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(56, 340, 483, 230);
		CustomerPanel_1.add(scrollPane_1);
		
		CustomerTable = new JTable();
		
		CustomerTable.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == CustomerTable) {
						int selectedRow = CustomerTable.getSelectedRow();
						if(selectedRow >= 0) {
							CustomerIDTextField_1.setText(CustomerTable.getModel().getValueAt(selectedRow, 0).toString());
							CustomerNameTextField_1.setText(CustomerTable.getModel().getValueAt(selectedRow, 1).toString());
							AddressTextField.setText( CustomerTable.getModel().getValueAt(selectedRow, 2).toString());
							MobileNumberTextField.setText(CustomerTable.getModel().getValueAt(selectedRow, 3).toString());
						}
				}
			}
		});
		
		CustomerTable.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Customer ID", "Customer Name", "Address", "Mobile No."
			}
		));
		CustomerTable.getColumnModel().getColumn(0).setPreferredWidth(85);
		CustomerTable.getColumnModel().getColumn(1).setPreferredWidth(86);
		CustomerTable.getColumnModel().getColumn(2).setPreferredWidth(85);
		CustomerTable.getColumnModel().getColumn(3).setPreferredWidth(85);
		
		theader_2.setFont(new Font("SansSerif", Font.BOLD, 15));
		DefaultTableCellRenderer centerRenderer_2 = new DefaultTableCellRenderer();
		centerRenderer_2.setHorizontalAlignment(JLabel.CENTER);
		for (int i = 0; i < CustomerTable.getColumnCount(); i++){
			CustomerTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer_2);
		}
		scrollPane_1.setViewportView(CustomerTable);
		
		CustomerRegistration_AddButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == CustomerRegistration_AddButton) {
					try {
						if(CustomerIDTextField_1.getText().isEmpty() || CustomerNameTextField_1.getText().isEmpty() ||
								AddressTextField.getText().isEmpty() || MobileNumberTextField.getText().isEmpty()) {
							throw new Exception("Text fields must be empty!");
						}
						else {
							r = (DefaultTableModel)CustomerTable.getModel();
							r.addRow(new Object[] {
									CustomerIDTextField_1.getText(),
									CustomerNameTextField_1.getText(),
									AddressTextField.getText(),
									MobileNumberTextField.getText()				
							});
							CustomerRegistrationClearFields();
						}
						
					}catch(Exception err) {
						err.printStackTrace();
					}
				}
			}
		});
		CustomerRegistration_AddButton.setFont(new Font("SansSerif", Font.BOLD, 16));
		CustomerRegistration_AddButton.setBounds(94, 277, 98, 27);
		CustomerPanel_1.add(CustomerRegistration_AddButton);
		
		CustomerRegistration_UpdateButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == CustomerRegistration_UpdateButton) {
					try {
						int selectedRow = CustomerTable.getSelectedRow();
						if(selectedRow >= 0) {
							
							if(CustomerIDTextField_1.getText().isEmpty() || CustomerNameTextField_1.getText().isEmpty() ||
									AddressTextField.getText().isEmpty() || MobileNumberTextField.getText().isEmpty()) {
									throw new Exception("Text fields must be empty!");
								}
							else {
								r.setValueAt(CustomerIDTextField_1.getText(), selectedRow, 0);
								r.setValueAt(CustomerNameTextField_1.getText(), selectedRow, 1);
								r.setValueAt(AddressTextField.getText(), selectedRow, 2);
								r.setValueAt(MobileNumberTextField.getText(), selectedRow, 3);
								CustomerRegistrationClearFields();							
							}
						}
						else {
							throw new Exception("Please select a row to update!");
						}
					}catch(Exception err) {
						err.printStackTrace();
					}
				}
			}
		});
		CustomerRegistration_UpdateButton.setFont(new Font("SansSerif", Font.BOLD, 16));
		CustomerRegistration_UpdateButton.setBounds(247, 277, 98, 27);
		CustomerPanel_1.add(CustomerRegistration_UpdateButton);
		
		CustomerRegistration_DeleteButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == CustomerRegistration_DeleteButton) {
					try {
						if(CustomerTable.getSelectedRow() >= 0) {
							r.removeRow(CustomerTable.getSelectedRow());	
							CustomerRegistrationClearFields();
						}
						else {
							throw new Exception("Please select a row to delete!");
						}
					}
					catch(Exception err) {
						err.printStackTrace();
					}

				}
			}
		});
		CustomerRegistration_DeleteButton.setFont(new Font("SansSerif", Font.BOLD, 16));
		CustomerRegistration_DeleteButton.setBounds(402, 277, 98, 27);
		CustomerPanel_1.add(CustomerRegistration_DeleteButton);
		
		CustomerIDTextField_1 = new JTextField();
		CustomerIDTextField_1.setFont(new Font("SansSerif", Font.BOLD, 15));
		CustomerIDTextField_1.setColumns(10);
		CustomerIDTextField_1.setBounds(226, 115, 322, 27);
		CustomerPanel_1.add(CustomerIDTextField_1);
		
		CustomerNameTextField_1 = new JTextField();
		CustomerNameTextField_1.setFont(new Font("SansSerif", Font.BOLD, 15));
		CustomerNameTextField_1.setColumns(10);
		CustomerNameTextField_1.setBounds(226, 162, 322, 27);
		CustomerPanel_1.add(CustomerNameTextField_1);
		
		JPanel RentalAvailabilityPanel = new JPanel();
		RentalAvailabilityPanel.setBackground(new Color(192, 192, 192));
		tabbedPane.addTab("New tab", null, RentalAvailabilityPanel, null);
		RentalAvailabilityPanel.setLayout(null);
		
		JLabel CustomerPanel_Title = new JLabel("Rental Availability");
		CustomerPanel_Title.setFont(new Font("SansSerif", Font.BOLD, 30));
		CustomerPanel_Title.setBounds(178, 24, 262, 44);
		RentalAvailabilityPanel.add(CustomerPanel_Title);
		
		JLabel CarID_Label = new JLabel("Car ID");
		CarID_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		CarID_Label.setBounds(134, 113, 59, 26);
		RentalAvailabilityPanel.add(CarID_Label);
		
		RentalAvailabilityComboBox.setBounds(227, 112, 133, 27);
		RentalAvailabilityPanel.add(RentalAvailabilityComboBox);
		
		JLabel CustomerID_Label = new JLabel("Customer ID");
		CustomerID_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		CustomerID_Label.setBounds(79, 158, 118, 26);
		RentalAvailabilityPanel.add(CustomerID_Label);
		
		RentalAvailability_CustomerIDTextField = new JTextField();
		
		RentalAvailability_CustomerIDTextField.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				if(e.getSource() == RentalAvailability_CustomerIDTextField) {
					r = (DefaultTableModel)CustomerTable.getModel();
					for(int i = 0; i < r.getRowCount(); i++) {
						if(RentalAvailability_CustomerIDTextField.getText().equals(r.getValueAt(i, 0).toString())) {
							RentalAvailability_CustomerNameTextField.setText(r.getValueAt(i, 1).toString());
						}
					}
				}
			}
		});

		RentalAvailability_CustomerIDTextField.setFont(new Font("SansSerif", Font.BOLD, 15));
		RentalAvailability_CustomerIDTextField.setColumns(10);
		RentalAvailability_CustomerIDTextField.setBounds(231, 160, 209, 27);
		RentalAvailabilityPanel.add(RentalAvailability_CustomerIDTextField);
		
		JLabel CustomerName_Label = new JLabel("Customer Name");
		CustomerName_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		CustomerName_Label.setBounds(48, 206, 151, 26);
		RentalAvailabilityPanel.add(CustomerName_Label);
		
		RentalAvailability_CustomerNameTextField.setFont(new Font("SansSerif", Font.BOLD, 15));
		RentalAvailability_CustomerNameTextField.setColumns(10);
		RentalAvailability_CustomerNameTextField.setBounds(231, 205, 209, 27);
		RentalAvailabilityPanel.add(RentalAvailability_CustomerNameTextField);
		
		JLabel CarID_Label_1 = new JLabel("(Currently Availables)");
		CarID_Label_1.setFont(new Font("SansSerif", Font.BOLD, 15));
		CarID_Label_1.setBounds(370, 110, 159, 26);
		RentalAvailabilityPanel.add(CarID_Label_1);
		
		JLabel RentalFee_Label = new JLabel("Rental Fee");
		RentalFee_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		RentalFee_Label.setBounds(95, 252, 101, 26);
		RentalAvailabilityPanel.add(RentalFee_Label);
		
		RentalAvailability_RentalFeeTextField = new JTextField();
		RentalAvailability_RentalFeeTextField.setFont(new Font("SansSerif", Font.BOLD, 15));
		RentalAvailability_RentalFeeTextField.setColumns(10);
		RentalAvailability_RentalFeeTextField.setBounds(230, 251, 209, 27);
		RentalAvailabilityPanel.add(RentalAvailability_RentalFeeTextField);
		
		JLabel Date_Label = new JLabel("Date");
		Date_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		Date_Label.setBounds(81, 302, 43, 26);
		RentalAvailabilityPanel.add(Date_Label);
		

		RentalAvailability_DateChooser.setBounds(134, 302, 124, 27);
		RentalAvailabilityPanel.add(RentalAvailability_DateChooser);
		
		JLabel DueDate_Label = new JLabel("Due Date");
		DueDate_Label.setFont(new Font("SansSerif", Font.BOLD, 20));
		DueDate_Label.setBounds(282, 302, 86, 26);
		RentalAvailabilityPanel.add(DueDate_Label);
		
		RentalAvailability_DueDateChooser.setBounds(378, 303, 124, 27);
		RentalAvailabilityPanel.add(RentalAvailability_DueDateChooser);
		
		JScrollPane scrollPane_2 = new JScrollPane();
		scrollPane_2.setBounds(34, 398, 524, 172);
		RentalAvailabilityPanel.add(scrollPane_2);
		
		RentalAvailability_Table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Car ID", "Customer ID", "Customer Name", "Rental Fee", "Date", "Due Date", "Status"
			}
		));
		RentalAvailability_Table.getColumnModel().getColumn(0).setPreferredWidth(53);
		RentalAvailability_Table.getColumnModel().getColumn(1).setPreferredWidth(100);
		RentalAvailability_Table.getColumnModel().getColumn(2).setPreferredWidth(105);
		RentalAvailability_Table.getColumnModel().getColumn(3).setPreferredWidth(105);
		RentalAvailability_Table.getColumnModel().getColumn(4).setPreferredWidth(105);
		RentalAvailability_Table.getColumnModel().getColumn(5).setPreferredWidth(105);
		RentalAvailability_Table.getColumnModel().getColumn(6).setPreferredWidth(60);
		
		theader_2.setFont(new Font("SansSerif", Font.BOLD, 15));
		DefaultTableCellRenderer centerRenderer_3 = new DefaultTableCellRenderer();
		centerRenderer_3.setHorizontalAlignment(JLabel.CENTER);
		for (int i = 0; i < RentalAvailability_Table.getColumnCount(); i++){
			RentalAvailability_Table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer_3);
		}
		
		scrollPane_2.setViewportView(RentalAvailability_Table);
		
		RentalAvailability_AddButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == RentalAvailability_AddButton) {
					try {
						if(RentalAvailabilityComboBox.getSelectedItem() == null ||RentalAvailability_CustomerIDTextField.getText().isEmpty() || RentalAvailability_CustomerNameTextField.getText().isEmpty() ||
								RentalAvailability_RentalFeeTextField.getText().isEmpty() ||RentalAvailability_DateChooser.getDate() == null || 
								RentalAvailability_DueDateChooser.getDate() == null) {
								throw new Exception("Fields must not be empty!");
						}
						else {
							s = (DefaultTableModel)RentalAvailability_Table.getModel();
							s.addRow(new Object[] {
									RentalAvailabilityComboBox.getSelectedItem(),
									RentalAvailability_CustomerIDTextField.getText(),
									RentalAvailability_CustomerNameTextField.getText(),
									RentalAvailability_RentalFeeTextField.getText(),
									RentalAvailability_DateChooser.getDate(),
									RentalAvailability_DueDateChooser.getDate(),
									"Rented"
							});
							RentalAvailabilityClearFields();
						}
						
					}catch(Exception err) {
						err.printStackTrace();
					}
				}
			}
		});
		RentalAvailability_AddButton.setFont(new Font("SansSerif", Font.BOLD, 16));
		RentalAvailability_AddButton.setBounds(207, 354, 196, 27);
		RentalAvailabilityPanel.add(RentalAvailability_AddButton);
		
		CarRegistrationButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == CarRegistrationButton) {
					tabbedPane.setSelectedIndex(0);
				}
			}
		});
		CarRegistrationButton.setBounds(47, 133, 119, 31);
		contentPane.add(CarRegistrationButton);
		
		CustomerRegistrationButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == CustomerRegistrationButton) {
					tabbedPane.setSelectedIndex(1);
				}
			}
		});
		CustomerRegistrationButton.setBounds(47, 185, 119, 31);
		contentPane.add(CustomerRegistrationButton);
		
		RentACarButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == RentACarButton) {
					tabbedPane.setSelectedIndex(2);
				}
			}
		});
		RentACarButton.setBounds(47, 239, 119, 31);
		contentPane.add(RentACarButton);
		
		manageGUI_LogoutButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource() == manageGUI_LogoutButton) {
					CarRentalSystemGUI c = new CarRentalSystemGUI();
					c.setVisible(true);
					c.setLocationRelativeTo(null);
					c.setResizable(false);
					dispose();
				}
			}
		});
		manageGUI_LogoutButton.setFont(new Font("SansSerif", Font.BOLD, 15));
		manageGUI_LogoutButton.setBounds(21, 520, 154, 31);
		contentPane.add(manageGUI_LogoutButton);
		
		JLabel CarRegistration_Title_2 = new JLabel("DashBoard");
		CarRegistration_Title_2.setFont(new Font("SansSerif", Font.BOLD, 30));
		CarRegistration_Title_2.setBounds(21, 22, 161, 44);
		contentPane.add(CarRegistration_Title_2);
		
		for(JButton f : buttons) {
			f.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			f.setBorder(BorderFactory.createEmptyBorder());
			f.setFocusable(false);
		}
	}
	
	public void CarRegistrationClearFields() {
		CarRegistrationNumbertTextField.setText("");
		MakeTextField.setText("");
		ModelTextField.setText("");
		AvailabilityComboBox.setSelectedItem(null);
	}
	
	public void CustomerRegistrationClearFields() {
		CustomerIDTextField_1.setText("");
		CustomerNameTextField_1.setText("");
		AddressTextField.setText("");
		MobileNumberTextField.setText("");	
	}
	
	public void RentalAvailabilityClearFields() {
		RentalAvailability_CustomerIDTextField.setText("");
		RentalAvailability_CustomerNameTextField.setText("");
		RentalAvailability_RentalFeeTextField.setText("");
		RentalAvailability_DateChooser.setDate(null);
		RentalAvailability_DueDateChooser.setDate(null);
	}
}
