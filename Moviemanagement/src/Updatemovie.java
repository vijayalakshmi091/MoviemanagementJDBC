import java.sql.*;

public class Updatemovie {
	public static void update()throws Exception{
	
	String url="jdbc:mysql://127.0.0.1:3306/college";
	String Username="root";
	String password="viji";
	String query="update movie set name='avengers' where id=101";
	Connection con=DriverManager.getConnection(url, Username, password);
	PreparedStatement pst=con.prepareStatement(query);
	pst.executeUpdate();
	con.close();
	
	}
	
	public static void main(String[]args) throws Exception {
		update();
		
	}
	

}
