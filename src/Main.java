import java.sql.*;
import java.util.Scanner;

public class Main {
    private static final String url="jdbc:mysql://localhost:3306/mydb";
     private  static  final String username ="root";
    private static final  String password="your_password";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        try {
            Connection connection=DriverManager.getConnection(url,username,password);
            Statement statement=connection.createStatement();
            Scanner sc =new Scanner(System.in);
            while(true){
                System.out.println("enter name :");
                String name = sc.next();
                System.out.println("enter age:");
                int age= sc.nextInt();
                System.out.println("enter marks: ");
                double marks = sc.nextDouble();
                System.out.println("enter more date (Y/N)");
                String choice =sc.next();
                String query =String.format("INSERT INTO student (name,age,marks)VALUES('%s',%d,%f)"
                        ,name,age,marks);

                statement.addBatch(query);

                if (choice.toUpperCase().equals("N")){
                    break;
                }

            }
            int[] ar=statement.executeBatch();

          /**  Statement statement =connection.createStatement();
            String query =String.format("UPDATE student SET marks=%f WHERE id= %d",85.2,2);

            //System.out.println("query"+query );

            int rowsAffected =statement.executeUpdate(query);
            if (rowsAffected>0){
                System.out.println("updated Successfully");

            }else {
                System.out.println("not updated inserted");
            }
*/for (int i = 0; i <ar.length ; i++) {
    if(ar[i]==0){
        System.out.println("query"+i+" not executed successfully");
    }

            }
        } catch (SQLException e ) {
            System.out.println(e.getMessage());
        }
    }
}