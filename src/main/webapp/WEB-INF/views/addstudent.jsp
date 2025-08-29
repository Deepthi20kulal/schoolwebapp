
<%@page import="p1.studentDTO" %>
<%@page import="java.util.*" %>
<!DOCTYPE html>
<html>
<body>
<form action="insert" method="POST">

    <label for="Studentid">Last name:</label><br>
      <input type="text" id="Studentid" value =""><br><br>
  <label for="Fname">First name:</label><br>
  <input type="text" id="fname" value =""><br>
  <label for="Lname">Last name:</label><br>
  <input type="text" id="lname" value =""><br><br>

  <label for="dob">Last name:</label><br>
  <input type="text" id="dob" value =""><br><br>

 Sum=<%=ob.getResult()%>
  <input type="submit" value="Submit">
</form>


</body>
</html>

