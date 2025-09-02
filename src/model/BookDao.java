package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookDao {

	String url = "jdbc:mysql://localhost:3306/roshan_jdbc", user = "root", pass = "root";
	Connection con;
	PreparedStatement ps;
	ResultSet rs;

	public BookDao() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(url, user, pass);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public boolean insertBook(Book obj) throws SQLException {
		String q = "insert into library values(?, ?, ?, ?)";
		ps = con.prepareStatement(q);

		ps.setInt(1, obj.getbId());
		ps.setString(2, obj.getbNm());
		ps.setString(3, obj.getbAu());
		ps.setDouble(4, obj.getbPr());

		int rows = ps.executeUpdate();

		if (rows > 0)
			return true;
		else
			return false;
	}

	public boolean updateBook(Book obj) throws SQLException {
		String q = "update library set bPr = ? where bId = ?";
		ps = con.prepareStatement(q);

		ps.setInt(2, obj.getbId());
		ps.setDouble(1, obj.getbPr());

		int rows = ps.executeUpdate();

		if (rows > 0)
			return true;
		else
			return false;
	}

	public boolean deleteBook(int i) throws SQLException {
		String q = "delete from library where bId = ?";
		ps = con.prepareStatement(q);

		ps.setInt(1, i);

		int rows = ps.executeUpdate();

		if (rows > 0)
			return true;
		else
			return false;
	}

	public ResultSet serachBook(int i) throws SQLException {
		String q = "select * from library where bId = ?";
		ps = con.prepareStatement(q);

		ps.setInt(1, i);

		rs = ps.executeQuery();
		
		return rs;
	}

}
