import java.sql.*;

import static java.lang.Class.forName;

public class demo {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        Class.forName("org.postgresql.Driver");

        int id =102;
        String name = "Mohan";
        int marks = 70;

        String url = "jdbc:postgresql://localhost:5432/demo";
        String uname = "postgres";
        String pass = "030516";
        String query = "insert into students values (?,?,?)";

        Connection con = DriverManager.getConnection(url,uname,pass);
        System.out.println("Connection Established");

        PreparedStatement st = con.prepareStatement(query);

        st.setInt(1,id);
        st.setString(2,name);
        st.setInt(3,marks);

        st.execute();

//        System.out.println(status);

//        rs.next();
//
//        System.out.println("S.no  |    Name    |    Marks");
//        while(rs.next()){
//            System.out.println(rs.getInt("sid")+"    |    "+rs.getString("sname")+"    |    "+rs.getInt("marks"));
//
//        }
//
//        String name = rs.getString("sname");
//
//
//        System.out.println("Name of the student is "+name);

        con.close();
        System.out.println("Connection Closed!!");
    }
}
