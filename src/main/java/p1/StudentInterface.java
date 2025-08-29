package p1;


//import org.example.dto.studentDTO;

import java.util.List;



interface addstudenInterface{
    public String addstudent(studentDTO s) throws Exception;
}


interface liststudenInterface{
    public List<studentDTO> getallstudents() throws Exception;
}


interface deletestudentInterface{
    public String deletestudent(studentDTO s) throws Exception;
}

public interface StudentInterface extends addstudenInterface,liststudenInterface, deletestudentInterface{

}


