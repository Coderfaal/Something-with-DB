package com.tcs.edureka;
import java.sql.*;

/**
 * Hello world!
 */


public class App {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        System.out.println("Hello FALGUNIII!");

        Class.forName("com.mysql.cj.jdbc.Driver");
        String url ="jdbc:mysql://localhost:3306/Training";
        String userName ="root";
        String password ="Root123$";


        Connection con = DriverManager.getConnection(url,userName,password);
        System.out.println(con+" :Connected Successfully");

        CallableStatement cs = con.prepareCall("{call UPDATE_EMPSAL2(?,?)}");
        cs.setInt(1,7902);
        cs.registerOutParameter(2, Types.INTEGER);

        cs.execute();
        int newSal =cs.getInt(2);
        System.out.println(newSal);
        System.out.println("__________________________");

        //delimiter //
        //create producer...





        cs=con.prepareCall("{?= call getSal(?)}");

        cs.registerOutParameter(1,Types.INTEGER); // the return value placeholder
        cs.setInt(2,7499);
        cs.execute();
        newSal=cs.getInt(1);
        System.out.println(newSal);

        /*CREATE function getSal(p_empno INT)
        Returns int deterministic
        BEGIN
        Set @tsal=0;
        Select sal into @tsal from EMP where empno=p_empno;
        Return @tsal;
        END //
*/





    }
}
