import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;

public class OrderFrame implements ActionListener
{
    JFrame f;
    JLabel l1,l2,l3;
    JTextField qty;
    JButton addBtn, finishBtn;
    JComboBox<String> menu;
    JTextArea billArea;

    int total = 0;
    Connection con;

    String items[] = {"Idli - 40", "Dosa - 35", "Poha - 25","Vada - 30" ,"Upma - 25", "Puri Bhaji - 30", "Vada Pav - 10",
        "Water Bottle - 10" , "Putarekulu - 300"
    };

    public OrderFrame()
    {
        connectDB();

        f = new JFrame("Order");
        f.setSize(450,500);
        f.setLayout(null);

        f.getContentPane().setBackground(new java.awt.Color(255, 228, 235));

        l1 = new JLabel("Select Item");
        l1.setBounds(50,50,100,30);

        menu = new JComboBox<>(items);
        menu.setBounds(150,50,150,30);

        l2 = new JLabel("Quantity");
        l2.setBounds(50,100,100,30);

        qty = new JTextField();
        qty.setBounds(150,100,150,30);

        addBtn = new JButton("Add Item ➕");
        addBtn.setBounds(150,150,120,30);
        addBtn.setBackground(new java.awt.Color(0,102,204));
        addBtn.setForeground(java.awt.Color.WHITE);

        billArea = new JTextArea();
        billArea.setBounds(50,200,300,120);
        billArea.setBackground(new java.awt.Color(245,245,245));
        billArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.BOLD, 14));

        l3 = new JLabel("Total Bill = 0");
        l3.setBounds(50,330,200,30);
        l3.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));

        finishBtn = new JButton("Finish Order ✔");
        finishBtn.setBounds(150,360,150,30);
        finishBtn.setBackground(new java.awt.Color(0,153,76));
        finishBtn.setForeground(java.awt.Color.WHITE);

        addBtn.addActionListener(this);
        finishBtn.addActionListener(this);

        f.add(l1); 
        f.add(menu);
        f.add(l2); 
        f.add(qty);
        f.add(addBtn); 
        f.add(billArea); 
        f.add(l3); 
        f.add(finishBtn);
        f.setVisible(true);
    }

    void connectDB()
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/canteenDB","root","root");
        }
        catch(Exception e)
        {
            con = null;
            System.out.println("DB connection failed "+e);
        }
    }

   public void actionPerformed(ActionEvent e)
    {
    if(e.getSource() == addBtn)
    {
        try
        {
            int quantity = Integer.parseInt(qty.getText().trim());

            if(quantity <= 0) {
                JOptionPane.showMessageDialog(f, "Enter a quantity greater than 0!");
                return;
            }

            String item = (String)menu.getSelectedItem();
            int price = 0;

            if(item.equals("Idli - 40")) price = 40;
            else if(item.equals("Dosa - 35")) price = 35;
            else if(item.equals("Poha - 25")) price = 25;
            else if(item.equals("Vada - 30")) price = 30;
            else if(item.equals("Upma - 25")) price = 25;
            else if(item.equals("Puri Bhaji - 30")) price = 30;
            else if(item.equals("Vada Pav - 10")) price = 10;
            else if(item.equals("Water Bottle - 10")) price = 10;
            else if(item.equals("Putarekulu - 300")) price = 300;

            int cost = price * quantity;
            total += cost;

            billArea.append(item + " x " + quantity + " = " + cost + "\n");
            l3.setText("Total Bill = " + total);

            
            if (con != null)
            {
                PreparedStatement ps = con.prepareStatement(
                "INSERT INTO orders(item,quantity,price,total,order_date) VALUES(?,?,?,?,?)");

                ps.setString(1, item);
                ps.setInt(2, quantity);
                ps.setInt(3, price);
                ps.setInt(4, cost);
                ps.setDate(5, java.sql.Date.valueOf(LocalDate.now()));

                ps.executeUpdate();
            }
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(f,"Enter valid quantity!");
        }
    }

    if(e.getSource() == finishBtn)
    {
        if(total == 0)
        {
            JOptionPane.showMessageDialog(f,"Please add items before finishing!");
        }
        else
        {
            JOptionPane.showMessageDialog(f,
                "Total Bill: " + total + "\nThank you!\nVisit Again!");

            total = 0;
            billArea.setText("");
            qty.setText("");
            l3.setText("Total Bill = 0");
            menu.setSelectedIndex(0);
        }
    }
}
}