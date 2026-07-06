package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class All_Patient_info extends JFrame {

    All_Patient_info(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,980,590);
        panel.setLayout(null);
        panel.setBackground(new Color(138, 190, 223));
        add(panel);

        JTable table = new JTable();
        table.setBounds(10,50,980,450);
        table.setBackground(new Color(138, 190, 223));
        panel.add(table);

        try{
            conn c = new conn();
            String q = "select * from patient_Info";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
            table.setFont(new Font("Tahoma",Font.BOLD,15));
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel label1 = new JLabel("ID");
        label1.setBounds(31,11,105,20);
        label1.setFont(new Font("Thoma",Font.BOLD,14));
        panel.add(label1);

        JLabel label2 = new JLabel("Number");
        label2.setBounds(150,11,105,20);
        label2.setFont(new Font("Thoma",Font.BOLD,14));
        panel.add(label2);

        JLabel label3 = new JLabel("Name");
        label3.setBounds(270,11,105,20);
        label3.setFont(new Font("Thoma",Font.BOLD,14));
        panel.add(label3);

        JLabel label4 = new JLabel("Gender");
        label4.setBounds(380,11,130,20);
        label4.setFont(new Font("Thoma",Font.BOLD,14));
        panel.add(label4);

        JLabel label5 = new JLabel("Disease");
        label5.setBounds(500,11,130,20);
        label5.setFont(new Font("Thoma",Font.BOLD,14));
        panel.add(label5);

        JLabel label6 = new JLabel("Room");
        label6.setBounds(620,11,130,20);
        label6.setFont(new Font("Thoma",Font.BOLD,14));
        panel.add(label6);

        JLabel label7 = new JLabel("Time");
        label7.setBounds(750,11,130,20);
        label7.setFont(new Font("Thoma",Font.BOLD,14));
        panel.add(label7);

        JLabel label8 = new JLabel("Deposit");
        label8.setBounds(870,11,105,20);
        label8.setFont(new Font("Thoma",Font.BOLD,14));
        panel.add(label8);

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
        setSize(980,600);
        setLayout(null);
        setLocation(330,200);
        setVisible(true);
    }

    public static void main(String[] args){
        new All_Patient_info();
    }
}
