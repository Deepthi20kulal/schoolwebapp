package p1;

//import org.example.dto.studentDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class studentDAO implements StudentInterface{
    @Override
    public String addstudent(studentDTO s) throws Exception {
        Connection co = DbConnect.getConnection();
        PreparedStatement ps= co.prepareStatement("insert into student values(?,?,?,?)");  // preparestatement is used to execute the qry
        ps.setString(1,s.getStudentid());
        ps.setString(2,s.getFname());
        ps.setString(3,s.getLname());
        ps.setString(4,s.getDob());

        ps.executeUpdate(); //to execute the qry if error throws exception

        return "qry executed successfully";


    }

    @Override
    public List<studentDTO> getallstudents() throws Exception {
        Connection co = DbConnect.getConnection();
        PreparedStatement ps=co.prepareStatement("select * from student");
        ResultSet rs =  ps.executeQuery();
        List<studentDTO>     l1= new ArrayList<>();
        while (rs.next()){
            l1.add(new studentDTO(rs.getString(1),(rs.getString(2)),(rs.getString(3)),(rs.getString(4))));
        }
        return l1;




    }

    @Override
    public String deletestudent(studentDTO s) throws Exception {
         Connection co = DbConnect.getConnection();
         PreparedStatement ps=co.prepareStatement("delete from student where studentid=(?)");
         ps.setString(1, s.getStudentid());
         ps.executeUpdate();

         return "record deleted";
    }
}
