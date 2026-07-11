import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import javax.swing.JButton;


public class Log2 extends JFrame /*implements ActionListener*/
{

	 Log2()
	{
		super("page-2-letsGift");
		
		this.setForeground(new Color(0, 0, 128));
		this.setBounds(100, 100, 706, 461);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.getContentPane().setLayout(null);
		this.setLocationRelativeTo(null);
        this.setResizable(false);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(0, 0, 690, 422);
		lblNewLabel.setIcon(new ImageIcon("Log1.JPG"));
		this.getContentPane().add(lblNewLabel);
		
		JButton btnNewButton = new JButton("Admin");
		btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                AdminLogin log = new AdminLogin();
                log.setVisible(true);
            }
        });
		btnNewButton.setBounds(357, 148, 130, 32);
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 15));
		btnNewButton.setBackground(new Color(0, 0, 139));
		btnNewButton.setForeground(Color.white);
		lblNewLabel.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton(" UserID");
		btnNewButton_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                Login log = new Login();
                log.setVisible(true);
            }
        });
		btnNewButton_1.setBounds(503, 148, 130, 32);
		btnNewButton_1.setBackground(new Color(0, 0, 139));
		btnNewButton_1.setForeground(Color.white);
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel.add(btnNewButton_1);
		
		JButton btnNewButton_3 = new JButton("Register");
		btnNewButton_3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                Registration log = new Registration();
                log.setVisible(true);
            }
        });
		btnNewButton_3.setBounds(503, 257, 130, 32);
		btnNewButton_3.setBackground(new Color(0, 0, 139));
		btnNewButton_3.setForeground(Color.white);
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel.add(btnNewButton_3);
		
		JButton btnNewButton_2 = new JButton("Back");
		
		btnNewButton_2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                Logo log = new Logo();
                log.setVisible(true);
            }
        });
		btnNewButton_2.setBounds(357, 257, 130, 32);
		btnNewButton_2.setBackground(new Color(0, 0, 139));
		btnNewButton_2.setForeground(Color.white);
		btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel.add(btnNewButton_2);
		
		JLabel lblNewLabel_1 = new JLabel("LetsGift");
		lblNewLabel_1.setBounds(240, 27, 224, 32);
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 40));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.add(lblNewLabel_1);
	}



	
}

		
	
