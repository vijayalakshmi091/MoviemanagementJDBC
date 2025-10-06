import java.sql.*;
public class Metadata {
	public static void main(String[]args) throws Exception {
		String url="jdbc:mysql://127.0.0.1:3306/college";
		String Username="root";
		String password="viji";
		String Query="select * from movie";
		Connection con=DriverManager.getConnection(url,Username,password);
		Statement st=con.createStatement();
		ResultSet rt=st.executeQuery(Query);
		
		ResultSetMetaData rsmd=rt.getMetaData();
		int columncount=rsmd.getColumnCount();
		System.out.println("Number of columns"      +     columncount);
		
		
		for(int i=1;i<=columncount;i++) {
			System.out.println("column"+i+":"+rsmd.getColumnName(i)+"("+rsmd.getColumnTypeName(i)+")");
			
		}
		
		
		
	}

}
