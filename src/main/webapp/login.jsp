<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<!DOCTYPE html>

<html>

<head>

<title>User Login</title>

<link rel="stylesheet" href="css/style.css">

</head>


<body>


	<div class="login-container">


		<div class="card">


			<h2>User Admin Portal</h2>


			<h3>Login</h3>



			<!-- Error Message -->

			<%
			String error = (String) request.getAttribute("error");

			if (error != null) {
			%>


			<p class="error">
				<%=error%>
			</p>


			<%
			}
			%>




			<form action="login" method="post" id="loginForm">


				<div class="form-group">


					<label> Email </label> <input type="email" name="email" id="email"
						placeholder="Enter email" required>


				</div>





				<div class="form-group">


					<label> Password </label> <input type="password" name="password"
						id="password" placeholder="Enter password" required>


				</div>




				<button type="submit">Login</button>



			</form>




			<p>

				Don't have an account? <a href="register.jsp"> Register </a>


			</p>



		</div>


	</div>



	<script src="js/login.js"></script>


</body>


</html>