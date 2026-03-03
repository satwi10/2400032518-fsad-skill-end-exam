<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  <h3>Employee Details</h3>
  <form action="InsertEmployeee" method="post">
  </form>
  <table>
  <tr>
     <td> Emp ID*</td>
     <td><input type="text" name="T1" /> </td>
     </tr>
     <tr>
     <td> Emp name*</td>
     <td><input type="text" name="T2" /> </td>
     </tr>
     <tr>
     <td> salary**</td>
     <td><input type="text" name="T3" /> </td>
     </tr>
     <tr>
     <td> </tr>
     <td><input type="submit" value="save"></td>
  </table>
</body>
</html>