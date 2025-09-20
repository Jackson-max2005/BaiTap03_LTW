<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="${pageContext.request.contextPath}/forgotpassword" method="post">
		<c:if test="${not empty alert}">
			<h3 style="color: red">${alert}</h3>
		</c:if>
		<div class="container">
			<h1>ForgotPassword</h1>
			<p>Please fill in this form to create an account.</p>
			<hr>

			<label for="usn"><b>Username</b></label> <input type="text"
				placeholder="Enter Username" name="usn" id="usn" required> <label
				for="email"><b>Email</b></label> <input type="text"
				placeholder="Enter Email" name="email" id="email" required>

			<label for="fname"><b>Fullname</b></label> <input type="text"
				placeholder="Enter Fullname" name="fname" id="fname" required>

			 <label
				for="phone"><b>Phone</b></label> <input type="text"
				placeholder="Enter UserPhone" name="phone" id="phone" required>
			<label
				for="newpassword"><b>New Password</b></label> <input type="text"
				placeholder="Enter your new password" name="newpassword" id="newpassword" required>

			<hr>

			<p>
				By creating an account you agree to our <a href="#">Terms &
					Privacy</a>.
			</p>
			<button type="submit" class="confirmbtn">Xac nhan</button>
		</div>

		<div class="container signin">
			<p>
				Already have an account? <a href="${pageContext.request.contextPath}/login">Sign in</a>.
			</p>
		</div>
	</form>

</body>
</html>