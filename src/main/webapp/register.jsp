<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<!DOCTYPE html>

<html>

<head>

<title>User Registration</title>

<link rel="stylesheet" href="css/style.css">

</head>


<body>


	<div class="login-container">


		<div class="card">


			<h2>User Admin Portal</h2>


			<h3>Create Account</h3>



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



			<!-- Success Message -->

			<%
			String message = (String) request.getAttribute("message");

			if (message != null) {
			%>

			<p class="success">
				<%=message%>
			</p>

			<%
			}
			%>





			<form action="user" method="post" id="registerForm">


				<input type="hidden" name="action" value="save">



				<div class="form-group">


					<label> First Name </label> <input type="text" name="firstName"
						id="firstName" placeholder="Enter first name" required>


				</div>





				<div class="form-group">


					<label> Last Name </label> <input type="text" name="lastName"
						id="lastName" placeholder="Enter last name" required>


				</div>






				<div class="form-group">


					<label> Email </label> <input type="email" name="email" id="email"
						placeholder="Enter email" required>


				</div>






				<div class="form-group">


					<label> Password </label> <input type="password" name="password"
						id="password" placeholder="Enter password" required>


				</div>






				<div class="form-group">


					<label> Role </label> <select name="role">


						<option value="USER">USER</option>


						<option value="ADMIN">ADMIN</option>


					</select>


				</div>






				<button type="submit">Register</button>



			</form>





			<p>

				Already have an account? <a href="login.jsp"> Login </a>


			</p>



		</div>


	</div>




	<script src="js/register.js"></script>


</body>


</html>