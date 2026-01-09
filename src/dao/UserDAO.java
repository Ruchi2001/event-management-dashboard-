// UserDAO.java placeholder
package dao;
import java.sql.*;
import util.DBUtil;


public class UserDAO {
public static ResultSet login(String email, String password) throws Exception {
Connection con = DBUtil.getConnection();
PreparedStatement ps = con.prepareStatement(
"SELECT * FROM users WHERE email=? AND password=?"
);
ps.setString(1, email);
ps.setString(2, password);
return ps.executeQuery();
}
}
