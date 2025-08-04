package myPackage;
import java.sql.*;

public class Main {

    public static void main(String [] args)throws ClassNotFoundException{

        String url="jdbc:mysql://localhost:3306/mydatabase";
        String username="root";
        String password="rehan@123";
        String query="SELECT * FROM employee";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("driver loaded");
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        try{
            Connection con =DriverManager.getConnection(url, username, password);
            System.out.println("connection established");
            Statement stmt =con.createStatement();
            ResultSet rs= stmt.executeQuery(query);
            while(rs.next()){
                int id = rs.getInt("id");
                String name=rs.getString("name");
                String job_title=rs.getString("job_title");
                double salary=rs.getDouble("salary");

                System.out.println("========");
                System.out.println("id :"+id);
                System.out.println("name :"+name);
                System.out.println("jobtitle :"+job_title);
                System.out.println("salary :"+salary);

            }

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
