import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

public class Choco extends JFrame implements ActionListener
{   
     Font f1;
	JLabel l;
	JPanel p1;
	JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12,b13,b14,b15;
	
	 Choco()
	{
		super("Select Chocolate--letsGift");
		
		Color c=new Color(0,0,139);
		Color c1= Color.white;
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.setSize(800,600);
		
		this.setLocationRelativeTo(null);
        this.setResizable(false);
		
		p1 = new JPanel();
		p1.setSize(new Dimension(800,600));
		p1.setBackground(new Color(0,0,66));
		p1.setLayout(null);
		
		JLabel l = new JLabel("");
		l.setBounds(0, 0, 800, 600);
		l.setIcon(new ImageIcon("Choco.JPG"));
		p1.add(l);
		
		
		
		
        f1 = new Font("Tahoma", Font.BOLD | Font.ITALIC, 15);
		
		b1 = new JButton("add");
		b1.setFont(f1);
		b1.setBackground(c);
		b1.setForeground(Color.white);
		b1.setBounds(5,289,89,23);
		b1.addActionListener(this);
		l.add(b1);
		this.add(l);
		
		b11 = new JButton("x");
		b11.setFont(f1);
		b11.setBackground(c);
		b11.setForeground(Color.red);
		b11.setBounds(158,289,65,23);
		b11.addActionListener(this);
		
		l.add(b11);
		this.add(l);
		
		b2 = new JButton("add");
		b2.setFont(f1);
		b2.setBackground(c);
		b2.setForeground(Color.white);
		b2.setBounds(312,289,89,23);
		b2.addActionListener(this);
		
		l.add(b2);
		this.add(l);
		b3 = new JButton("x");
		b3.setFont(f1);
		b3.setBackground(c);
		b3.setForeground(Color.red);
		b3.setBounds(440,289,65,23);
		b3.addActionListener(this);
		
		l.add(b3);
		this.add(l);
		b4 = new JButton("add");
		b4.setBackground(c);
		b4.setFont(f1);
		b4.setForeground(Color.white);
		b4.setBounds(575,289,89,23);
		b4.addActionListener(this);
		
		l.add(b4);
		this.add(l);
		b5 = new JButton("x");
		b5.setBackground(c);
		b5.setFont(f1);
		b5.setForeground(Color.red);
		b5.setBounds(685,289,65,23);
		b5.addActionListener(this);
		
		l.add(b5);
		this.add(l);
		
		
		b6 = new JButton("add");
		b6.setFont(f1);
		b6.setBackground(c);
		b6.setForeground(Color.white);
		b6.setBounds(5,527,89,23);
		b6.addActionListener(this);
		
		l.add(b6);
		this.add(l);
		
		b15= new JButton("cart");
		b15.setFont(f1);
		b15.setForeground(Color.red);
		b15.setBackground(c);
		b15.setBounds(677,20,95,30);
		b15.addActionListener(this);
		l.add(b15);
		this.add(l);
		b7 = new JButton("x");
		b7.setFont(f1);
		b7.setBackground(c);
		b7.setForeground(Color.red);
		b7.setBounds(158,527,65,23);
		b7.addActionListener(this);
		
		l.add(b7);
		this.add(l);
		b8 = new JButton("x");
		b8.setFont(f1);
		b8.setBackground(c);
		b8.setForeground(Color.red);
		b8.setBounds(424,527,65,23);
		b8.addActionListener(this);
		
		l.add(b8);
		this.add(l);
		b9= new JButton("next");
		b9.setFont(f1);
		b9.setForeground(c1);
		b9.setBackground(c);
		b9.setBounds(334,20,85,30);
		b9.addActionListener(this);
		
		l.add(b9);
		this.add(l);
		
		b10= new JButton("back");
		b10.setFont(f1);
		b10.setForeground(c1);
		b10.setBackground(c);
		b10.setBounds(10,20,85,30);
		b10.addActionListener(this);
		l.add(b10);
		this.add(l);
		
		b12= new JButton("add");
		b12.setFont(f1);
		b12.setBackground(c);
		b12.setForeground(Color.white);
		b12.setBounds(575,527,65,23);
		b12.addActionListener(this);
		l.add(b12);
		this.add(l);
		
		b13= new JButton("x");
		b13.setFont(f1);
		b13.setBackground(c);
		b13.setForeground(Color.red);
		b13.setBounds(685,527,65,23);
		b13.addActionListener(this);
		l.add(b13);
		this.add(l);
		
		b14= new JButton("add");
		b14.setFont(f1);
		b14.setBackground(c);
		b14.setForeground(Color.white);
		b14.setBounds(273,527,89,23);
		b14.addActionListener(this);
		l.add(b14);
		this.add(l);
		
	}
	public void actionPerformed(ActionEvent ae)
		{
	
			
	     if(ae.getSource()==b10)
			{
				Login b=new Login();
				this.setVisible(false);
				b.setVisible(true);
			}
			else if (ae.getSource()==b9)
			{
				Teddy e=new Teddy();
				this.setVisible(false);
				e.setVisible(true);
			}
			else if (ae.getSource()==b1)
			{JOptionPane.showMessageDialog(null,"added","cart",
			JOptionPane.INFORMATION_MESSAGE);
				Watch.bill= Watch.bill+100;
			}
			else if (ae.getSource()==b2)
			{JOptionPane.showMessageDialog(null,"added","cart",
			JOptionPane.INFORMATION_MESSAGE);
				Watch.bill=Watch.bill+100;
			}
			else if (ae.getSource()==b3)
			{JOptionPane.showMessageDialog(null,"removed","cart",
			JOptionPane.INFORMATION_MESSAGE);
				Watch.bill=Watch.bill-100;
			}
			else if (ae.getSource()==b4)
			{JOptionPane.showMessageDialog(null,"added","cart",
			JOptionPane.INFORMATION_MESSAGE);
				Watch.bill=Watch.bill+100;
			}
			else if (ae.getSource()==b11)
			{JOptionPane.showMessageDialog(null,"added","cart",
			JOptionPane.INFORMATION_MESSAGE);
				Watch.bill=Watch.bill+100;
			}
			else if (ae.getSource()==b5)
			{JOptionPane.showMessageDialog(null,"removed","cart",
			JOptionPane.INFORMATION_MESSAGE);
				Watch.bill=Watch.bill-100;
			}
			else if (ae.getSource()==b6)
			{JOptionPane.showMessageDialog(null,"added","cart",
			JOptionPane.INFORMATION_MESSAGE);
				Watch.bill=Watch.bill+100;
			}
			else if (ae.getSource()==b7)
			{JOptionPane.showMessageDialog(null,"removed","cart",
			JOptionPane.INFORMATION_MESSAGE);
				Watch.bill=Watch.bill-100;
			}
			else if (ae.getSource()==b8)
			{JOptionPane.showMessageDialog(null,"removed","cart",
			JOptionPane.INFORMATION_MESSAGE);
				Watch.bill= Watch.bill-100;
			}
			else if (ae.getSource()==b12)
			{
				JOptionPane.showMessageDialog(null,"added","cart",
			JOptionPane.INFORMATION_MESSAGE);
				Watch.bill= Watch.bill+100;
			}
			else if (ae.getSource()==b13)
			{
				Watch.bill=Watch.bill-100;
				JOptionPane.showMessageDialog(null,"removed","cart",
			JOptionPane.INFORMATION_MESSAGE);
			}
			else if (ae.getSource()==b14)
			{ 
		JOptionPane.showMessageDialog(null,"added","cart",
			JOptionPane.INFORMATION_MESSAGE);
				Watch.bill=Watch.bill+100;
			}
			else if (ae.getSource()==b15)
			{ 
		
				Bill e=new Bill();
				this.setVisible(false);
				e.setVisible(true);  ;
			}
			
		}
		
		int paybill()
		{
			return Watch.bill;
		}
}