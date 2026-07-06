package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reception extends JFrame {

    public Reception() {

        //Add Panel

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(8, 180, 1960, 800);
        panel.setBackground(new Color(138, 190, 223));
        add(panel);

        //Add panel1


        JPanel panel1 = new JPanel();
        panel1.setLayout(null);
        panel1.setBounds(8, 5, 1950, 150);
        panel1.setBackground(new Color(138, 190, 223));
        add(panel1);

        //Add button

        JButton btn1 = new JButton("Add new patient");
        btn1.setBounds(30, 15, 200, 30);
        btn1.setBackground(new Color(246, 224, 120));
        panel1.add(btn1);
        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new New_Patient();

            }


        });

        JButton btn2 = new JButton("Room");
        btn2.setBounds(30, 57, 200, 30);
        btn2.setBackground(new Color(246, 224, 120));
        panel1.add(btn2);
        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Room();

            }
        });

        JButton btn3 = new JButton("Department");
        btn3.setBounds(30, 98, 200, 30);
        btn3.setBackground(new Color(246, 224, 120));
        panel1.add(btn3);
        btn3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Department();

            }
        });


        JButton btn4 = new JButton(" Employees Information");
        btn4.setBounds(270, 15, 200, 30);
        btn4.setBackground(new Color(246, 224, 120));
        panel1.add(btn4);
        btn4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Employee_Information();
            }
        });

        JButton btn5 = new JButton(" Patient Information");
        btn5.setBounds(270, 57, 200, 30);
        btn5.setBackground(new Color(246, 224, 120, 255));
        panel1.add(btn5);
        btn5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new All_Patient_info();

            }
        });

        JButton btn6 = new JButton(" Patient Discharge");
        btn6.setBounds(270, 98, 200, 30);
        btn6.setBackground(new Color(246, 224, 120));
        panel1.add(btn6);
        btn6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new patient_discharge();

            }
        });

        JButton btn7 = new JButton(" Update Patient Details");
        btn7.setBounds(510, 15, 200, 30);
        btn7.setBackground(new Color(246, 224, 120));
        panel1.add(btn7);
        btn7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new update_patient_details();

            }
        });

        JButton btn8 = new JButton(" Ambulance Details");
        btn8.setBounds(510, 59, 200, 30);
        btn8.setBackground(new Color(246, 224, 120));
        panel1.add(btn8);
        btn8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Ambulance();

            }
        });

        JButton btn9 = new JButton(" Search Room");
        btn9.setBounds(510, 98, 200, 30);
        btn9.setBackground(new Color(246, 224, 120));
        panel1.add(btn9);
        btn9.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new SearchRoom();

            }
        });

        JButton btn11 = new JButton(" Logout ");
        btn11.setBounds(750, 15, 200, 30);
        btn11.setBackground(new Color(246, 224, 120));
        panel1.add(btn11);
        btn11.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new Login();

            }
        });

        //Add icon dr

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/dr.png"));
        Image image = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(image);
        JLabel label = new JLabel(i2);
        label.setBounds(1500, 0, 250, 250);
        panel1.add(label);


        //Add icon amb


        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icon/amb.png"));
        Image image1 = i11.getImage().getScaledInstance(300, 100, Image.SCALE_DEFAULT);
        ImageIcon i22 = new ImageIcon(image1);
        JLabel label1 = new JLabel(i22);
        label1.setBounds(1100, 0, 300, 100);
        panel1.add(label1);


        ImageIcon i111 = new ImageIcon(ClassLoader.getSystemResource("icon/city_hospital.png"));
        Image image2 = i111.getImage().getScaledInstance(1200, 600, Image.SCALE_DEFAULT);
        ImageIcon i222 = new ImageIcon(image2);
        JLabel label2 = new JLabel(i222);
        label2.setBounds(325, 50, 1200, 600);
        panel.add(label2);





        setSize(1950,1090);
        getContentPane().setBackground(Color.BLUE);
        setLayout(null);

        setVisible(true);
    }
    public static void main(String[] args) {
        new Reception();
    }
}
