import java.awt.*;
import javax.swing.*;
import java.awt.event.*;


public class Admin extends JFrame {
	
	
	private Container c;
    private ImageIcon logo;
    private JLabel label1, imgLabel;
    private Font f1;
    private JButton btn1, btn2, btn3,nBtn;
 
	 
	
	 Admin()
	{
		super("page-4-lets gift");
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       
        this.setSize(900, 500);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
       c.setBackground(Color.white);

        

        // Logo
        logo = new ImageIcon(getClass().getResource("logo.gif"));
        imgLabel = new JLabel(logo);
        imgLabel.setBounds(20, 40, logo.getIconWidth(), logo.getIconHeight());
        c.add(imgLabel);
		
        JLabel lblNewLabel_1 = new JLabel("LetsGift---Admin");
        lblNewLabel_1.setForeground(new Color(0, 0, 139));
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 40));
        lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_1.setBounds(242, 11, 402, 34);
        c.add(lblNewLabel_1);
		
		f1 = new Font("Tahoma", Font.BOLD | Font.ITALIC, 25);
		
		
		btn1 = new JButton("User Information");
        btn1.setBounds(480, 100, 400, 50);
        btn1.setFont(f1);
     
        btn1.setForeground(Color.WHITE);
        btn1.setBackground(new Color(0,0,139));
        c.add(btn1);
		
		btn2 = new JButton("Admin Password");
        btn2.setBounds(480, 200, 400, 50);
        btn2.setFont(f1);
     
        btn2.setForeground(Color.WHITE);
        btn2.setBackground(new Color(0,0,139));
        c.add(btn2);
		
		
		
		btn3 = new JButton("Back");
        btn3.setBounds(480, 400, 400, 50);
        btn3.setFont(f1);
        btn3.setForeground(Color.WHITE);
        btn3.setBackground(new Color(0,0,139));
        c.add(btn3);
        
		nBtn = new JButton("");
        nBtn.setBounds(0, 0, 0, 0);
        c.add(nBtn);
		

        // User Info
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                UserData u = new UserData();
                u.setVisible(true); 
            }
        });
        
		 btn3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                
                setVisible(false);
                Log2 frame = new Log2();
                frame.setVisible(true); 
            }
        });
        
		 btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
				setVisible(false);
                AdminPassword ap = new AdminPassword();
                ap.setVisible(true);
            }
        });
    }

  
}
