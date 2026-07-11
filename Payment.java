import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Payment extends JFrame{

	 
	 JTextField textField;
     JTextField textField_1;
     JTextField textField_2;
     JTextField textField_3;
     JTextField textField_4;

	

	public Payment() {
		initialize();
	}

	public void initialize() {
		
		
			
	        this.getContentPane().setBackground(new Color(0,0,65));
	        this.setBounds(100, 100, 550, 500);
			this.setLocationRelativeTo(null);
			this.setResizable(false);
	        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        this.getContentPane().setLayout(null);

	        JLabel lblNewLabel_1 = new JLabel("We Acceptonly ");
	        lblNewLabel_1.setForeground(Color.white);
	        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 20));
	        lblNewLabel_1.setBounds(64, 78, 114, 24);
	        this.getContentPane().add(lblNewLabel_1);

	        JLabel lblNewLabel_2 = new JLabel("");
	        lblNewLabel_2.setIcon(new ImageIcon("Card2.JPG"));
	        lblNewLabel_2.setBounds(215, 62, 70, 53);
	        this.getContentPane().add(lblNewLabel_2);

	        JLabel lblNewLabel_3 = new JLabel("");
	        lblNewLabel_3.setIcon(new ImageIcon("Card1.JPG"));
	        lblNewLabel_3.setBounds(306, 62, 76, 53);
	        this.getContentPane().add(lblNewLabel_3);

	        JLabel lblNewLabel_4 = new JLabel("Card Details");
	        lblNewLabel_4.setForeground(Color.white);
	        lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 20));
	        lblNewLabel_4.setBounds(64, 137, 200, 27);
	        this.getContentPane().add(lblNewLabel_4);

	        JLabel lblNewLabel_5 = new JLabel("Name of Card");
	        lblNewLabel_5.setForeground(Color.white);
	        lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 14));
	        lblNewLabel_5.setBounds(64, 174, 114, 24);
	        this.getContentPane().add(lblNewLabel_5);

	        textField = new JTextField();
	        textField.setFont(new Font("Tahoma", Font.BOLD, 14));
	        textField.setForeground(Color.white);
	        textField.setBackground(new Color(192, 192, 192));
	        textField.setBounds(197, 177, 172, 19);
	        this.getContentPane().add(textField);
	        textField.setColumns(10);

	        JLabel lblNewLabel_6 = new JLabel("Card Number");
	        lblNewLabel_6.setForeground(Color.white);
	        lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 18));
	        lblNewLabel_6.setBounds(64, 208, 114, 24);
	        this.getContentPane().add(lblNewLabel_6);

	        textField_1 = new JTextField();
	        textField_1.setFont(new Font("Tahoma", Font.BOLD, 14));
	        textField_1.setForeground(Color.white);
	        textField_1.setBackground(new Color(192, 192, 192));
	        textField_1.setBounds(197, 211, 172, 19);
	        this.getContentPane().add(textField_1);
	        textField_1.setColumns(10);

	        JLabel lblNewLabel_7 = new JLabel("Valid On");
	        lblNewLabel_7.setForeground(Color.white);
	        lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 18));
	        lblNewLabel_7.setBounds(64, 242, 93, 24);
	        this.getContentPane().add(lblNewLabel_7);

	        textField_2 = new JTextField();
	        textField_2.setFont(new Font("Tahoma", Font.BOLD, 14));
	        textField_2.setForeground(Color.white);
	        textField_2.setBackground(new Color(192, 192, 192));
	        textField_2.setBounds(136, 245, 82, 19);
	        this.getContentPane().add(textField_2);
	        textField_2.setColumns(10);

	        JLabel lblNewLabel_8 = new JLabel("CVV Code");
	        lblNewLabel_8.setForeground(Color.white);
	        lblNewLabel_8.setFont(new Font("Tahoma", Font.PLAIN, 18));
	        lblNewLabel_8.setBounds(228, 244, 93, 20);
	        this.getContentPane().add(lblNewLabel_8);

	        textField_3 = new JTextField();
	        textField_3.setFont(new Font("Tahoma", Font.BOLD, 14));
	        textField_3.setForeground(Color.white);
	        textField_3.setBackground(new Color(192, 192, 192));
	        textField_3.setBounds(320, 245, 45, 19);
	        this.getContentPane().add(textField_3);
	        textField_3.setColumns(10);

	        JButton btnNewButton = new JButton("Confirm Payment");
	        btnNewButton.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		String nameOnCard = textField.getText();
	                String cardNumber = textField_1.getText();
	                String validOn = textField_2.getText();
	                String cvvCode = textField_3.getText();
	                
	                if (nameOnCard.isEmpty() || cardNumber.isEmpty() || validOn.isEmpty() || cvvCode.isEmpty()) {
	                    JOptionPane.showMessageDialog(null, "Please fill all of the fields.", "Warning!",
	                            JOptionPane.WARNING_MESSAGE);
	                } else {
	                    
	                	JOptionPane.showMessageDialog(null, "Payment Successfully Completed.",
                                "Payment Complete", JOptionPane.WARNING_MESSAGE);                       
                  
						
                       
	                }
	        	}
	        });
	        btnNewButton.setForeground(new Color(0,0,65));
	        btnNewButton.setBackground(new Color(192, 192, 192));
	        btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 12));
	        btnNewButton.setBounds(230, 369, 200, 21);
	        this.getContentPane().add(btnNewButton);

	        JButton btnNewButton_2 = new JButton("Back");
	        btnNewButton_2.setForeground(new Color(0,0,65));
	        btnNewButton_2.setBackground(new Color(192, 192, 192));
	        btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 11));
	        btnNewButton_2.setBounds(64, 369, 85, 21);
	        this.getContentPane().add(btnNewButton_2);
	        

	        btnNewButton_2.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent ae) {
					
	                setVisible(false);
					Logo o=new Logo();
					o.setVisible(true);
	            }
	        });

	        JPanel panel = new JPanel();
	        panel.setBackground(new Color(75, 0, 130));
	        panel.setBounds(0, 0, 752, 45);
	        this.getContentPane().add(panel);
	        	        panel.setLayout(null);
	        
	        	        JLabel lblNewLabel = new JLabel("Complete Your Payment");
	        	        lblNewLabel.setBounds(41, 10, 322, 35);
	        	        panel.add(lblNewLabel);
	        	        lblNewLabel.setForeground(new Color(255, 255, 255));
	        	        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
	        	        
	        	        JLabel lblNewLabel_5_1 = new JLabel("Amount");
	        	        lblNewLabel_5_1.setForeground(Color.white);
	        	        lblNewLabel_5_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
	        	        lblNewLabel_5_1.setBounds(64, 305, 114, 24);
	        	        this.getContentPane().add(lblNewLabel_5_1);
	        	        
	        	        textField_4 = new JTextField();
	        	        textField_4.setForeground(new Color(75, 0, 130));
	        	        textField_4.setFont(new Font("Tahoma", Font.BOLD, 14));
	        	        textField_4.setColumns(10);
	        	        textField_4.setBackground(Color.LIGHT_GRAY);
	        	        textField_4.setBounds(197, 308, 172, 19);
	        	        this.getContentPane().add(textField_4);
	}

}
