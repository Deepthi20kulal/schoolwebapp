
<%@page import="addto.AddDTO" %>
<!DOCTYPE html>
<html>
<body>

<%
AddDTO ob= new AddDTO();
String msg= "";
if(request.getAttribute("ob")!=null){
ob=(AddDTO)request.getAttribute("ob");
}
if(request.getAttribute("msg")!=null){
msg=(String)request.getAttribute("msg");
}

%>

<h2>HTML Forms</h2>

<%=msg%>
<form action="add1" method="POST">

  <label for="num1">First name:</label><br>
  <input type="text" id="num1" name="num1" value ="<%=ob.getNum1()%>"><br>
  <label for="num2">Last name:</label><br>
  <input type="text" id="num2" name="num2" value ="<%=ob.getNum2()%>"><br><br>

 Sum=<%=ob.getResult()%>
  <input type="submit" value="Submit">
</form>

</body>
</html>

