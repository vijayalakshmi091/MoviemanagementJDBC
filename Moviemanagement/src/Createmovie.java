import java.sql.*;

public class Createmovie  {
	
	public static void create() throws Exception {
		String url="jdbc:mysql://127.0.0.1:3306/college";
		String Username="root";
		String password="viji";
		String query="insert into movie values(?,?)";
		Connection con=DriverManager.getConnection(url,Username,password);
		PreparedStatement pst=con.prepareStatement(query);
		pst.setInt(1,103);
		pst.setString(2,"avatar");
		pst.executeUpdate();
		con.close();
		
	}
	public static void main(String[]args) throws Exception {
		create();
		
	}

}
