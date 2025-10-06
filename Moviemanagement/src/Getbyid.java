import java.sql.*;
public class Getbyid {
	public  static void getbyid() throws Exception {
		String url="jdbc:mysql://127.0.0.1:3306/college";
		String Username="root";
		String password="viji";
		String query="Select *from movie where id=103";
		Connection con=DriverManager.getConnection(url,Username,password);
		Statement st=con.createStatement();
		ResultSet rs=st.executeQuery(query);
		while(rs.next()) {
			System.out.println("Movie id" + rs.getInt(1));
			System.out.println("Movie name" + rs.getString(2));
		}
		
	}
public static void main(String[]args)  throws Exception{
	getbyid();
}
}
