package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Ambulance extends JFrame{

    Ambulance(){
        JPanel panel = new JPanel();
        panel.setBounds(5,5,890,590);
        panel.setLayout(null);
        panel.setBackground(new Color(138, 190, 223));
        add(panel);

        JTable table = new JTable();
        table.setBounds(10,40,900,450);
        table.setBackground(new Color(138, 190, 223));
        panel.add(table);

        try{
            conn c = new conn();
            String q = "select * from Ambulance";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
            table.setFont(new Font("Tahoma",Font.BOLD,15));
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel label1 = new JLabel("Name");
        label1.setBounds(10,11,105,20);
        label1.setFont(new Font("Thoma",Font.BOLD,14));
        panel.add(label1);

        JLabel label2 = new JLabel("Gender");
        label2.setBounds(190,11,105,20);
        label2.setFont(new Font("Thoma",Font.BOLD,14));
        panel.add(label2);

        JLabel label3 = new JLabel("car_name");
        label3.setBounds(366,11,105,20);
        label3.setFont(new Font("Thoma",Font.BOLD,14));
        panel.add(label3);

        JLabel label4 = new JLabel("Available");
        label4.setBounds(550,11,105,20);
        label4.setFont(new Font("Thoma",Font.BOLD,14));
        panel.add(label4);

        JLabel label5 = new JLabel("Location");
        label5.setBounds(730,11,105,20);
        label5.setFont(new Font("Thoma",Font.BOLD,14));
        panel.add(label5);



        JButton Button = new JButton("Back");
        Button.setBounds(450,510,120,40);
        Button.setBackground(Color.black);
        Button.setForeground(Color.WHITE);
        panel.add(Button);
        Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });



        setUndecorated(true);
        setSize(900,600);
        setLayout(null);
        setLocation(330,200);
        setVisible(true);
    }


   public static void main(String [] args) {
        new Ambulance();
    }
}
