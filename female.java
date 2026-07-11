import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class female extends JFrame implements ActionListener
{    
		JLabel l;
	//JTextField t1;
	JPanel p1;
	JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11;
	static int bill=0;
	static String[] Orderlist=new String[100];
	 female()
	{
		super("Select teddys--letsGift");
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		ImageIcon te = new ImageIcon("te.JPG");
         
        l=new JLabel(te);
        
      //  l.setSize(657,456);
        this.add(l);
	  //  this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setSize(657,456);
		
		b1 = new JButton("add");
		b1.setFont(new Font("Comic Sans MS",Font.BOLD,10));
		b1.setForeground(Color.black);
		b1.setBounds(40,180,60,20);
		b1.addActionListener(this);
		
		l.add(b1);
		this.add(l);
		b11 = new JButton("x");
		b11.setFont(new Font("Comic Sans MS",Font.BOLD,10));
		b11.setForeground(Color.black);
		b11.setBounds(140,180,60,20);
		b11.addActionListener(this);
		
		l.add(b11);
		this.add(l);
		
		b2 = new JButton("add");
		b2.setFont(new Font("Comic Sans MS",Font.BOLD,10));
		b2.setForeground(Color.black);
		b2.setBounds(250,150,60,20);
		b2.addActionListener(this);
		
		l.add(b2);
		this.add(l);
		b3 = new JButton("add");
		b3.setFont(new Font("Comic Sans MS",Font.BOLD,10));
		b3.setForeground(Color.black);
		b3.setBounds(380,150,60,20);
		b3.addActionListener(this);
		
		l.add(b3);
		this.add(l);
		b4 = new JButton("add");
		b4.setFont(new Font("Comic Sans MS",Font.BOLD,10));
		b4.setForeground(Color.black);
		b4.setBounds(510,150,60,20);
		b4.addActionListener(this);
		
		l.add(b4);
		this.add(l);
		b5 = new JButton("add");
		b5.setFont(new Font("Comic Sans MS",Font.BOLD,10));
		b5.setForeground(Color.black);
		b5.setBounds(80,340,60,20);
		b5.addActionListener(this);
		
		l.add(b5);
		this.add(l);
		
		
		b6 = new JButton("add");
		b6.setFont(new Font("Comic Sans MS",Font.BOLD,10));
		b6.setForeground(Color.black);
		b6.setBounds(250,340,60,20);
		b6.addActionListener(this);
		
		l.add(b6);
		this.add(l);
		
		
		b7 = new JButton("add");
		b7.setFont(new Font("Comic Sans MS",Font.BOLD,10));
		b7.setForeground(Color.black);
		b7.setBounds(380,340,60,20);
		b7.addActionListener(this);
		
		l.add(b7);
		this.add(l);
		b8 = new JButton("add");
		b8.setFont(new Font("Comic Sans MS",Font.BOLD,10));
		b8.setForeground(Color.black);
		b8.setBounds(500,340,60,20);
		b8.addActionListener(this);
		
		l.add(b8);
		this.add(l);
		b9= new JButton("next");
		b9.setFont(new Font("Comic Sans MS",Font.BOLD,10));
		b9.setForeground(Color.black);
		b9.setBounds(550,390,60,20);
		b9.addActionListener(this);
		
		l.add(b9);
		this.add(l);
		
		b10= new JButton("back");
		b10.setFont(new Font("Comic Sans MS",Font.BOLD,10));
		b10.setForeground(Color.black);
		b10.setBounds(10,390,60,20);
		b10.addActionListener(this);
		l.add(b10);
		this.add(l);
		
		
	}
	public void actionPerformed(ActionEvent ae)
		{
	
			
	     if(ae.getSource()==b9)
			{/*
				bengal b=new bengal();
				this.setVisible(false);
				b.setVisible(true);*/
			}
			else if (ae.getSource()==b10)
			{
				/*Wmk o=new Wmk();
				this.setVisible(false);
				o.setVisible(true);*/
			}
		}
}