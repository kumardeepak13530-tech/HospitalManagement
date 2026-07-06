package hospital.management.system;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class conn {

   public Connection connection;
   public Statement  statement;

    public conn(){
        try {
              Class.forName("com.mysql.cj.jdbc.Driver");


            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_management_system","root","9084");


           statement = connection.createStatement();



            System.out.println("Database Connected Successfully!");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new conn();
    }
}
