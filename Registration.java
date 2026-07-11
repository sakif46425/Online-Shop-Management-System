import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;
import java.lang.*;
import java.io.*;
import java.nio.file.*;
import java.time.*;
import java.time.format.*;


public class Registration extends JFrame 
{   
    public Container c;
    private ImageIcon  logo;
    private JLabel label1, imgLabel;
    private Font f1, f2, f3, f4, f5, f6;
    private JTextField tf1, tf2, tf4, tf5;
    private JComboBox securityQ;
    private JButton btn1, btn2, btn3, btn4, nBtn;
    private JPasswordField tf3;
    private int a, b;

	 Registration()
	{
		super("page-2-lets gift");
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(900, 500);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.white);

       
        logo = new ImageIcon(getClass().getResource("logo.gif"));
        imgLabel = new JLabel(logo);
        imgLabel.setBounds(20, 40, logo.getIconWidth(), logo.getIconHeight());
        c.add(imgLabel);
        JLabel lblNewLabel_1 = new JLabel("LetsGift");
        lblNewLabel_1.setForeground(new Color(0, 0, 139));
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 40));
        lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_1.setBounds(242, 11, 232, 34);
        c.add(lblNewLabel_1);
        
        f1 = new Font("Tahoma", Font.BOLD | Font.ITALIC, 25);
        f2 = new Font("Tahoma", Font.BOLD | Font.ITALIC,  25);
        f3 = new Font("Tahoma", Font.BOLD | Font.ITALIC,  25);
        f4 = new Font("Tahoma", Font.BOLD | Font.ITALIC,  15);
        f5 = new Font("Tahoma", Font.BOLD | Font.ITALIC,  15);
        f6 = new Font("Tahoma", Font.BOLD | Font.ITALIC,  15);

        
        label1 = new JLabel();
        label1.setText("Give Your Details ");
        label1.setBounds(480, 25, 500, 50);
        label1.setFont(f1);
        label1.setForeground(new Color(0,0,139));
        c.add(label1);

        
        label1 = new JLabel();
        label1.setText("User Name");
        label1.setBounds(480, 75, 500, 50);
        label1.setForeground(new Color(0,0,139));
        label1.setFont(f4);
        c.add(label1);

        tf1 = new JTextField();
        tf1.setBounds(650, 85, 200, 30);
        tf1.setFont(f5);
        tf1.setForeground(new Color(0,0,139));
        c.add(tf1);

        
        label1 = new JLabel();
        label1.setText("Email");
        label1.setBounds(480, 110, 500, 50);
        label1.setFont(f4);
        label1.setForeground(new Color(0,0,139));

        c.add(label1);

        tf2 = new JTextField();
        tf2.setBounds(650, 120, 200, 30);
        tf2.setFont(f5);
        c.add(tf2);

        
        label1 = new JLabel();
        label1.setText("Password");
        label1.setBounds(480, 145, 500, 50);
        label1.setFont(f4);
        label1.setForeground(new Color(0,0,139));
        c.add(label1);

        tf3 = new JPasswordField();
        tf3.setBounds(650, 155, 200, 30);
        tf3.setFont(f2);
        tf3.setEchoChar('*');
        c.add(tf3);

        
        label1 = new JLabel();
        label1.setText("Question");
        label1.setBounds(480, 180, 500, 50);
        label1.setForeground(new Color(0,0,139));
        label1.setFont(f4);
        c.add(label1);

        String[] secQsn = { "select safety qustion...", "Your Hobby?", "Your favorite food?",
                "your favorite color?", "Your favorite book?" };
        securityQ = new JComboBox(secQsn);
        securityQ.setBounds(650, 190, 200, 30);
        securityQ.setSelectedIndex(0);
        securityQ.setFont(f5);
        securityQ.setForeground(new Color(0,0,139));
        securityQ.setBackground(Color.white);
        c.add(securityQ);

       
        label1 = new JLabel();
        label1.setText("Answer");
        label1.setBounds(480, 215, 500, 50);
        label1.setFont(f4);
        label1 .setForeground(new Color(0,0,139));
        c.add(label1);

        tf4 = new JTextField();
        tf4.setBounds(650, 225, 200, 30);
        tf4.setFont(f5);
        c.add(tf4);

        
        label1 = new JLabel();
        label1.setText("Captcha");
        label1.setBounds(480, 280, 500, 50);
        label1 .setForeground(new Color(0,0,139));
        label1.setFont(f4);
        c.add(label1);

        tf5 = new JTextField();
        tf5.setBounds(700, 280, 150, 50);
        tf5.setFont(f5);
        c.add(tf5);

        // To get a random number for captcha
        Random rand = new Random();
        int a = rand.nextInt(10);
        int b = rand.nextInt(10);

        
        label1 = new JLabel();
        label1.setText(" " + a + " + " + b + " ");
        label1.setBounds(570, 280, 130, 50);
        label1.setFont(f4);
        label1.setForeground(Color.black);
       
        label1.setOpaque(true);
        c.add(label1);

        

        
        btn1 = new JButton("Exit");
        btn1.setBounds(53, 400, 170, 40);
        btn1.setFont(f2);
        
        btn1.setForeground(Color.red);
        btn1.setBackground(new Color(0,0,139));
        c.add(btn1);

        btn2 = new JButton("Back");
        btn2.setBounds(251, 400, 170, 40);
        btn2.setFont(f2);
        
        btn2.setForeground(Color.WHITE);
        btn2.setBackground(new Color(0,0,139));
        c.add(btn2);

        btn3 = new JButton("Reset");
        btn3.setBounds(450, 400, 170, 40);
        btn3.setFont(f2);
        
        btn3.setForeground(Color.WHITE);
        btn3.setBackground(new Color(0,0,139));
        c.add(btn3);

        btn4 = new JButton("Register");
        btn4.setBounds(649, 400, 170, 40);
        btn4.setFont(f2);
        
        btn4.setForeground(Color.WHITE);
        btn4.setBackground(new Color(0,0,139));
        c.add(btn4);

        nBtn = new JButton("");
        nBtn.setBounds(0, 0, 0, 0);
        c.add(nBtn);

        
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                System.exit(0);
            }
        });

        
        btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                Log2 frame = new Log2();
                frame.setVisible(true);
            }
        });

        
        btn3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

               setVisible(false);
                Registration frame = new Registration();
                frame.setVisible(true);
            }
        });

       
        btn4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                String textField1 = tf1.getText().toLowerCase(); // User Name
                String textField2 = tf2.getText(); // Email
                String textField3 = tf3.getText(); // Password
                String textField4 = tf4.getText(); // Security Question Answer
                String textField5 = tf5.getText(); // Captcha
                String secQsn = String.valueOf(securityQ.getSelectedItem()); // Security Question
                int result = 0;

                if (textField5.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all of the fields.", "Warning!",
                            JOptionPane.WARNING_MESSAGE);
                } else {
                    result = Integer.parseInt(tf5.getText());
                    if (textField1.isEmpty() || textField2.isEmpty() || textField3.isEmpty() || textField4.isEmpty()
                            || textField5.isEmpty() || ((securityQ.getSelectedIndex()) == 0)) {
                        JOptionPane.showMessageDialog(null, "Please fill all of the fields.", "Warning!",
                                JOptionPane.WARNING_MESSAGE);
                    } else if (result != (a + b)) {
                        JOptionPane.showMessageDialog(null, "Wrong Captcha.", "Warning!", JOptionPane.WARNING_MESSAGE);
                    } else {

                        try {
                            File file = new File("user_data.txt");
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            FileWriter fw = new FileWriter(file, true);
                            BufferedWriter bw = new BufferedWriter(fw);
                            PrintWriter pw = new PrintWriter(bw);

                            LocalDateTime myDateObj = LocalDateTime.now();
                            DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("HH:mm a, dd/MM/yyyy");

                            String timeAndDate = myDateObj.format(myFormatObj);

                            pw.println("User Name : " + textField1);
                            pw.println("Password : " + textField3);
                            pw.println("Email : " + textField2);
                            pw.println("Security Question : " + secQsn);
                            pw.println("Answer : " + textField4);
                            pw.println("Time & Date : " + timeAndDate);
                            pw.println("===============================================");
                            pw.close();

                        } catch (Exception ex) {
                            System.out.print(ex);
                        }

                        JOptionPane.showMessageDialog(null, "Registration Successfully Completed.",
                                "Registration Complete", JOptionPane.WARNING_MESSAGE);
                        setVisible(false);
                        Login l = new Login();
                        l.setVisible(true);
                    }
                }
            }
        });
    }

  
}
