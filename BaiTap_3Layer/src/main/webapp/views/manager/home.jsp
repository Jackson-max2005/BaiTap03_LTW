<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  day la trang home cua manager
   ${sessionScope.account.fullname}
  <a href="${pageContext.request.contextPath}/logout">Đăng xuất</a>
  
</body>
</html>