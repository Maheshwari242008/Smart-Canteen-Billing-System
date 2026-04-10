import javax.swing.*;
import java.awt.event.*;
 
public class HomeFrame implements ActionListener
{
    JFrame f;
    JButton startBtn;

    HomeFrame()
    {
        f = new JFrame("Welcome");
        f.setSize(500,500);
        f.setLayout(null);

        // Background
       f.getContentPane().setBackground(new java.awt.Color(230, 240, 255));

        // Title
        JLabel title = new JLabel("🍽 SMART CANTEEN SYSTEM");
        title.setBounds(60,80,400,40);
        title.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 24));
        title.setForeground(new java.awt.Color(0,128,0));

        // Button
        startBtn = new JButton("Start Order ➜");
        startBtn.setBounds(150,160,200,40);
        startBtn.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 16));
        startBtn.setBackground(new java.awt.Color(0,153,76));
        startBtn.setForeground(java.awt.Color.WHITE);
        startBtn.setFocusPainted(false);

        startBtn.addActionListener(this);

        f.add(title);
        f.add(startBtn);

        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e)
    {
	if(e.getSource() == startBtn)
	{
        	new OrderFrame();
        	f.dispose();
	}
    }

    public static void main(String[] args)
    {
        new HomeFrame();
    }
}