import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*; 

public class Bill extends JFrame implements ActionListener
{    
  JLabel l1,l2,l3,l4;
		JTextField t1,t2;
		JButton b1,b2; 
		JPanel p1,p2;
	Bill()
	{  
	super("billPage-lets gift");
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.setSize(600,400);
		
		this.setLocationRelativeTo(null);
        this.setResizable(false);
		
		p1 = new JPanel();
		p1.setSize(new Dimension(600,400));
		p1.setBackground(new Color(0,0,66));
		p1.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(0, 0, 690, 422);
		lblNewLabel.setIcon(new ImageIcon("Log1.JPG"));
		p1.add(lblNewLabel);
		
		l1 = new JLabel("Total Bill");
		l1.setFont(new Font("Tahoma",Font.BOLD,40));
		l1.setForeground(Color.black);
		l1.setBounds(180,30,300,40);
		lblNewLabel.add(l1);
		
		l1 = new JLabel("");
		l1.setFont(new Font("Tahoma",Font.BOLD,15));
		l1.setForeground(Color.black);
		l1.setBounds(250,150,200,30);
		l1.setText(String.valueOf(Watch.bill));
	lblNewLabel.add(l1);
		
	    b1 = new JButton("Next");
		b1.setFont(new Font("Tahoma",Font.BOLD,15));
		b1.setForeground(Color.white);
		b1.setBackground(Color.red);
		b1.setBounds(450,300,100,25);
		b1.addActionListener(this);
		p1.add(b1);
	    this.add(p1);		
       
	}
	public void actionPerformed(ActionEvent ae)
		{
			if(ae.getSource()==b1)
			{  setVisible(false);
		        Payment p=new Payment();
				p.setVisible(true);
			}
}
}