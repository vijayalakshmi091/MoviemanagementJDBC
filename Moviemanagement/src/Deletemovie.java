import java.sql.*;

public class Deletemovie {
	public static void delete()  throws Exception{
		String url="jdbc:mysql://127.0.0.1:3306/college";
		String Username="root";
		String password="viji";
		String query="delete from movie  where id = 101";
		Connection con=DriverManager.getConnection(url, Username, password);
		PreparedStatement pst=con.prepareStatement(query);
		pst.executeUpdate();
		con.close();
		
		
	}
	public static void main(String[]args) throws Exception {
		delete();
		
	}

}
