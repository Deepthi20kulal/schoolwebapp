package p1;

public class studentDTO {
    String studentid;
    String fname;
    String lname;
    String dob;

    public studentDTO(String studentid, String fname, String lname, String dob) {
        this.studentid = studentid;
        this.fname = fname;
        this.lname = lname;
        this.dob = dob;
    }

    public studentDTO() {

    }

    public String getStudentid() {

        return studentid;
    }

    public void setStudentid(String studentid) {

        this.studentid = studentid;
    }

    public String getFname() {

        return fname;
    }

    public void setFname(String fname) {

        this.fname = fname;
    }

    public String getLname() {

        return lname;
    }

    public void setLname(String lname) {

        this.lname = lname;
    }

    public String getDob() {

        return dob;
    }

    public void setDob(String dob) {

        this.dob = dob;
    }
}
