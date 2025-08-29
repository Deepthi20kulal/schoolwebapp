
<%@page import="p1.studentDTO" %>
<%@page import="java.util.*" %>
<!DOCTYPE html>
<html>
<body>

<%
List<studentDTO> l1= new ArrayList<>();
String msg= "";
if(request.getAttribute("list")!=null){
l1=(List<studentDTO>)request.getAttribute("list");
}
if(request.getAttribute("msg")!=null){
msg=(String)request.getAttribute("msg");
}

%>
<table border ="1">
<tr>
<th>Student ID: </th>
<th>Student Fname: </th>
<th>Student Lname: </th>
<th>Student Dob: </th>
</tr>
<%
for(studentDTO x:l1){
%>

<tr>
<td><%=x.getStudentid()%></td>
<td><%=x.getFname()%></td>
<td><%=x.getLname()%></td>
<td><%=x.getDob()%></td>
</tr>
<%
}
%>
</table>


</body>
</html>

