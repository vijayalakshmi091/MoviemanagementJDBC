import java.sql.*;
public class Getmovie {
	public  static void get()  throws Exception{
		String url="jdbc:mysql://127.0.0.1:3306/college";
		String Username="root";
		String password="viji";
		String query="select * from movie";
		Connection con=DriverManager.getConnection(url,Username,password);
		Statement st=con.createStatement(
				ResultSet.TYPE_SCROLL_INSENSITIVE,
				ResultSet.CONCUR_UPDATABLE
				);
		ResultSet rs=st.executeQuery(query);
		if( rs.last()) {
			System.out.println("Last movie:"+rs.getString("name"));
		}
		if(rs.first()) {
			System.out.println("First movie:"+rs.getString("name"));
		}
		if(rs.first()) {
			rs.updateString(1, "Tarzan");
			rs.updateRow();
			con.close();
			Syste.out.println("First row updated")
		}
	}
	public static void main(String []args) throws Exception {
		get();
		
	}

}

