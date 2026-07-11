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

public class Logo extends JFrame 
{     
   private ImageIcon icon, logo;
   private JLabel label1, imgLabel;
    
	 Logo()
	{
		super("page-1-lets gift");
		
		//JLabel l;
		
		this.setBounds(100, 100, 730, 405);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
        this.setResizable(false);
		this.getContentPane().setLayout(null);
		
		logo = new ImageIcon(getClass().getResource("logo.gif"));
        imgLabel = new JLabel(logo);
		imgLabel.setBounds(0, 0, logo.getIconWidth(), logo.getIconHeight());
        this.add(imgLabel);
		this.getContentPane().add(imgLabel);
		
		JLabel lblNewLabel_1 = new JLabel("LetsGift");
		lblNewLabel_1.setForeground(new Color(0, 0, 139));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 40));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(242, 11, 232, 34);
		this.getContentPane().add(lblNewLabel_1);
		
		JButton btnNewButton = new JButton("Click here to visit");
		btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                Log2 log = new Log2();
                log.setVisible(true);
            }
        });
		btnNewButton.setBackground(new Color(253, 245, 230));
		btnNewButton.setForeground(new Color(0, 0, 128));
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 15));
		btnNewButton.setBounds(497, 169, 209, 66);
		this.getContentPane().add(btnNewButton);
	}
}