import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Demo{
    //create three to store sql database credentials
    private static final String url = "jdbc:mysql://localhost:3306/testdb";
    private static final String username = "root";
    private static final String password = "Sweta@123";

      public static void main(String args[]){
        try{
          //load the driver 
          Class.forName("com.mysql.cj.jdbc.Driver");
          
          //connection with database
          Connection conn = DriverManager.getConnection(url, username, password);
          System.out.println("Connected with database successfully!!");

          //statement to execute query --> using statement interface.
          Statement statement = conn.createStatement();

          // to delete the data from table --> using DELETE query
          String query = String.format("Delete from students where id = %d", 2);
          int rows_affected = statement.executeUpdate(query);
          if(rows_affected>0){
            System.out.print(rows_affected + " rows deleted successfully");
          }else{
            System.out.print("No data deleted");
          }

          // to update the data into table --> using UPDATE query
          // String query = String.format("Update students set age = %d where id = %d", 55, 3);
          // int rows_affected = statement.executeUpdate(query);
          // if(rows_affected > 0){
          //   System.out.print("data update successfully");
          // }else{
          //   System.out.print("error in update data");
          // }

          // to insert the data into tables --> using INSERT query
          // String query = String.format("Insert into students (id, name, age) values (%d, '%s', %d)", 3 ,"Rahul", 51);

          // int rows_affected = statement.executeUpdate(query);
          // if(rows_affected > 0){
          //   System.out.print("Data insert successfully");
          // }else{
          //   System.out.print("Data insert Failed");
          // }

          // to retrieve the data from the tables --> using SELECT query.
          // String query = "select * from students";
          // ResultSet result = statement.executeQuery(query);

          // int i = 0;
          // while(result.next()){
          //   int ID = result.getInt("id");
          //   String Name = result.getString("name");
          //   int Age = result.getInt("age");
          //   System.out.println(i + " " + ID + " " + Name + " " + Age);
          //   i++;
          // }
          
          // close the connection
          conn.close();
          
        }catch(Exception e){
          System.out.println(e.getMessage());
        }
    }
}