package p1;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnect {
//singleton
    //connection is class from java.sql
    private static  Connection co = null;   // initially connection is not there
    public static Connection getConnection() throws Exception{
        if(co==null){
            Class.forName("com.mysql.cj.jdbc.Driver"); // driver for msql
            co=DriverManager.getConnection("jdbc:mysql://localhost:3306/school","root","pass@word1");
        }
        return co;
    } //  throws to handle error centrally



}
