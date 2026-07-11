import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;
import java.lang.*;
import java.io.*;
import java.nio.file.*;

public class AdminLogin extends JFrame 
{
	
	private Container c;
    private ImageIcon icon, logo;
    private JLabel label1, imgLabel,l;
    private Font f1, f2, f3, f4, f5, f6;
    private JTextField tf1;
    private JButton btn1, btn2,nBtn;
    private JPasswordField tf2;
 

	 AdminLogin()
	{
		super("page-5-letsGift");
		
		this.setForeground(new Color(0, 0, 128));
		this.setBounds(100, 100, 706, 461);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.getContentPane().setLayout(null);
		this.setLocationRelativeTo(null);
        this.setResizable(false);
		JLabel l = new JLabel("");
		l.setBounds(0, 0, 690, 422);
		l.setIcon(new ImageIcon("Log1.JPG"));
		this.getContentPane().add(l);
		f1 = new Font("Tahoma", Font.BOLD | Font.ITALIC, 40);
        f2 = new Font("Tahoma", Font.BOLD | Font.ITALIC, 20);
		
		label1 = new JLabel();
        label1.setText("Admin Login");
        label1.setBounds(220, 50, 500, 90);
		label1.setForeground(new Color(0,0,139));
        label1.setFont(f1);
        l.add(label1);
		
		label1 = new JLabel();
        label1.setText("Name");
        label1.setBounds(230, 145, 300, 50);
		label1.setForeground(new Color(0,0,139));
        label1.setFont(f2);
        l.add(label1);

        tf1 = new JTextField();
        tf1.setBounds(400, 145, 220, 35);
		tf1.setForeground(new Color(0,0,139));
        tf1.setFont(f2);
        l.add(tf1);

        // Password
        label1 = new JLabel();
        label1.setText("Password");
        label1.setBounds(230, 215, 300, 50);
		label1.setForeground(new Color(0,0,139));
        label1.setFont(f2);
        l.add(label1);

        tf2 = new JPasswordField();
        tf2.setBounds(400, 215, 220, 35);
		tf2.setForeground(new Color(0,0,139));
        tf2.setFont(f2);
        l.add(tf2);
		
		btn1 = new JButton("Back");
        btn1.setBounds(50, 325, 215, 50);
        btn1.setFont(f2);
        btn1.setForeground(Color.WHITE);
        btn1.setBackground(new Color(0,0,139));
        l.add(btn1);

        btn2 = new JButton("Login");
        btn2.setBounds(300, 325, 215, 50);
        btn2.setFont(f2);
        btn2.setForeground(Color.WHITE);
        btn2.setBackground(new Color(0,0,139));
        l.add(btn2);

        nBtn = new JButton("");
        nBtn.setBounds(0, 0, 0, 0);
        l.add(nBtn);
		
		 // Back Button
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                Log2 o = new Log2();
                o.setVisible(true);
            }
        });
		
		  // Login Button
        btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                String textField1 = tf1.getText().toLowerCase(); // Admin Name
                String textField2 = tf2.getText(); // Password

                if (textField1.isEmpty() || textField2.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all of the fields.", "Warning!",
                            JOptionPane.WARNING_MESSAGE);
                } else {

                    try {

                        String userNameS = "Name : " + textField1;
                        String passwordS = "Password : " + textField2;
                        BufferedReader reader = new BufferedReader(new FileReader("admin_data.txt"));

                        int totalLines = 0;
                        while (reader.readLine() != null)
                            totalLines++;
                        reader.close();

                        for (int i = 0; i <= totalLines; i++) {
                            String line = Files.readAllLines(Paths.get("admin_data.txt")).get(i);
                            if (line.equals(userNameS)) {
                                String line2 = Files.readAllLines(Paths.get("admin_data.txt")).get((i + 1));
                                if (line2.equals(passwordS)) {
                                    JOptionPane.showMessageDialog(null, " Login Successful.","Admin",
                                            JOptionPane.WARNING_MESSAGE);

                                    setVisible(false);
                                    Admin o = new Admin();
                                    o.setVisible(true);
                                    break;
                                }
                            }
                        }
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Invalid Name or Password!", "Warning!",
                                JOptionPane.WARNING_MESSAGE);
                    }
                }
            }
        });
    }

  
}


    
