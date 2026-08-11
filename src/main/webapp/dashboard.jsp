<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>


<!DOCTYPE html>

<html>

<head>

<title>User Admin Dashboard</title>

<link rel="stylesheet" href="css/style.css">

</head>


<body>


	<div class="container">


		<!-- Header -->

		<div class="header">


			<h2>User Admin Portal</h2>


			<div class="user-info">

				Welcome, <strong> ${loggedUser.firstName} </strong> | <a
					href="logout"> Logout </a>

			</div>


		</div>





		<!-- Error Message -->

		<c:if test="${not empty error}">

			<div class="error">${error}</div>

		</c:if>





		<!-- Success Message -->

		<c:if test="${not empty message}">

			<div class="success">${message}</div>

		</c:if>





		<!-- Add User Form -->


		<div class="card">


			<h3>Add New User</h3>


			<form action="user" method="post" id="addUserForm">


				<input type="hidden" name="action" value="save"> <input
					type="text" name="firstName" placeholder="First Name" required>



				<input type="text" name="lastName" placeholder="Last Name" required>




				<input type="email" name="email" placeholder="Email" required>




				<input type="password" name="password" id="password"
					placeholder="Password" required> <select name="role">


					<option value="USER">USER</option>


					<option value="ADMIN">ADMIN</option>


				</select>




				<button type="submit">Add User</button>


			</form>


		</div>







		<!-- Search User -->


		<div class="card">


			<h3>Search User</h3>



			<form action="user" method="get" id="searchForm">


				<input type="hidden" name="action" value="search"> <input
					type="text" id="keyword" name="keyword"
					placeholder="Search by name or email">



				<button type="submit">Search</button>



				<a href="dashboard"> Reset </a>



			</form>


		</div>







		<!-- User List -->


		<div class="card">


			<h3>All Users</h3>



			<table>


				<thead>


					<tr>

						<th>ID</th>

						<th>Name</th>

						<th>Email</th>

						<th>Role</th>

						<th>Action</th>


					</tr>


				</thead>





				<tbody>



					<c:forEach var="user" items="${users}">


						<tr>


							<td>${user.id}</td>



							<td>${user.firstName}${user.lastName}</td>



							<td>${user.email}</td>



							<td>${user.role}</td>




							<td><a href="user?action=edit&id=${user.id}"> Edit </a> | <a
								class="delete-user" href="user?action=delete&id=${user.id}">

									Delete </a></td>


						</tr>



					</c:forEach>



				</tbody>


			</table>


		</div>





	</div>





	<script src="js/dashboard.js"></script>


</body>


</html>