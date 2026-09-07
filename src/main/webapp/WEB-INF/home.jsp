
<%
response.setHeader("Cache-Control", "no-cahe,no-store,must-revalidate");
response.setHeader("Pragma", "no-cache");
response.setHeader("Expires", "0");
response.setDateHeader("Expires", -1);
%>

<!DOCTYPE html>
<html>
<%@page language="java" pageEncoding="UTF-8"%>
<%@page import="java.io.PrintWriter"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page import="jakarta.servlet.http.Cookie"%>

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>MKJC</title>


<link rel="stylesheet"
      href="<%= request.getContextPath() %>/assets/css/all.min.css">

<link rel="stylesheet"
      href="<%= request.getContextPath() %>/assets/css/tempusdominus-bootstrap-4.min.css">

<link rel="stylesheet"
      href="<%= request.getContextPath() %>/assets/css/adminlte.min.css">

<link rel="stylesheet"
      href="<%= request.getContextPath() %>/assets/css/fontawesome.min.css">

<link rel="icon"
      type="image/x-icon"
      href="<%= request.getContextPath() %>/assets/img/logo.png">
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/dataTables.bootstrap4.min.css">
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/responsive.bootstrap4.min.css">
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/sansuriya.css">
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/calendar/css/main.min.css">
<style>
#scrolltobtn {
	/*   display: none; */
	position: fixed;
	bottom: 35px;
	right: 30px;
	z-index: 99999999;
	font-size: 10px;
	border: none;
	outline: none;
	background-color: red;
	color: white;
	cursor: pointer;
	padding: 8px;
	border-radius: 50px;
}

#scrolltobtn:hover {
	background-color: #555;
}

body {
	background: #ececec;
}
/*Hidden class for adding and removing*/
.lds-dual-ring.hidden {
	display: none;
}

/*Add an overlay to the entire page blocking any further presses to buttons or other elements.*/
.overlay {
	position: fixed;
	top: 38%;
	left: 50%;
	width: 100%;
	height: 100vh;
	background: rgba(192, 192, 192, .8);
	z-index: 999;
	opacity: 1;
	transition: all 0.5s;
	z-index: 3000;
}

/*Spinner Styles*/
.lds-dual-ring {
	display: inline-block;
	width: 80px;
	height: 80px;
}

.lds-dual-ring:after {
	content: "";
	display: block;
	width: 64px;
	height: 64px;
	margin: 5% auto;
	border-radius: 50%;
	border: 6px solid #fff;
	border-color: #fff transparent #fff transparent;
	animation: lds-dual-ring 1.2s linear infinite;
}

@
keyframes lds-dual-ring { 0% {
	transform: rotate(0deg);
}

100
%
{
transform
:
rotate(
360deg
);
}
}

/* Core anchor wrapper layer constraint */
.content-wrapper {
	position: relative;
	/* CRUCIAL: Keeps the absolute loader bounded inside this container */
	min-height: 200px;
	/* Prevents collapsing when the container goes empty during HTML replacement */
}

/* Localised element background blocker */
.loader-overlay {
	display: none;
	position: absolute;
	/* Changed from fixed to follow content-wrapper dimensions */
	top: 0;
	left: 0;
	width: 100%;
	height: 100%;
	background-color: rgba(255, 255, 255, 0.85);
	/* Smooth white overlay masking content changes */
	z-index: 999;
	/* Higher than content tables but lower than global dropdowns */
	justify-content: center;
	align-items: center;
	border-radius: 4px;
}

.spinner-box {
	text-align: center;
}

.loading-spinner {
	width: 40px;
	/* Marginally downscaled for inline component integration layouts */
	height: 40px;
	margin: 0 auto 12px auto;
	border: 4px solid #f3f3f3;
	border-top: 4px solid #0d6efd;
	border-radius: 50%;
	animation: spin-kf 1s linear infinite;
}

.loading-text {
	font-family: system-ui, -apple-system, sans-serif;
	margin: 0;
	color: #495057;
    font-size: 20px;
    font-weight: 500;
}

@
keyframes spin-kf { 0% {
	transform: rotate(0deg);
}
100
%
{
transform
:
rotate(
360deg
);
}
}
</style>

</head>
<body onpageshow="if(event.persisted) noBack();"
	class="hold-transition sidebar-mini layout-fixed">
	<%-- <p>Context Path: <%= request.getContextPath() %></p> --%>
	<button id="scrolltobtn" title="Go to top">Top</button>

	
	<div class="wrapper">



		<!-- Navbar -->
		<nav
			class="main-header navbar navbar-expand navbar-white navbar-light">
			<!-- Left navbar links -->
			<ul class="navbar-nav">
				<li class="nav-item"><a class="nav-link" data-widget="pushmenu"
					href="#" role="button"><i class="fas fa-bars"></i></a></li>
				<li class="nav-item d-none d-sm-inline-block"><script
						src="<%=request.getContextPath()%>/assets/js/moment.min.js"></script>
					<a href="<%=request.getContextPath()%>/home" class="nav-link">
						<i class="fa fa-home" aria-hidden="true"></i> Home
				</a></li>

				<li class="nav-item d-none d-sm-inline-block"><span
					class="nav-link" style="color: red">
						<h3>2026-2027</h3>
				</span></li>
				

			</ul>

			<!-- Right navbar links -->
			<ul class="navbar-nav ml-auto">



				<li class="nav-item"><a class="nav-link"
					data-widget="fullscreen" href="#" role="button"> <i
						class="fas fa-expand-arrows-alt"></i>
				</a></li>

				<li class="nav-item d-none d-md-inline-block d-sm-inline-block p-0">
					<div class="form-inline my-2 my-lg-0" id="clockdiv">

						<label><div id="clock" class="form-inline my-2 my-lg-0 "></div></label>

					</div>
				</li>

				<li class="nav-item">
					

					<!--<form action="<%=request.getContextPath()%>/LogoutServlet"
						method="post">
						<input type="submit" class="btn btn-outline-success"
							value="Logout">
					</form>  -->
				</li>
			</ul>
		</nav>
		<!-- /.navbar -->

		<!-- Main Sidebar Container -->
		<aside class="main-sidebar sidebar-dark-primary elevation-4"
			style="background-color: #2d625d">
			<!-- dark -->
			<!-- Brand Logo -->
			<a href="" class="brand-link"> <!-- <img src="img/collogo123.jpg" alt="Logo" class="brand-image img-circle elevation-3" style="opacity: .8"> -->
				<span class="brand-text font-weight-light"><h3>
						<b>MKJC HUB</b>
					</h3></span>
			</a>

			<!-- Sidebar -->
			<div class="sidebar">
				<!-- Sidebar user panel (optional) -->
				<div class="user-panel mt-3 pb-3 mb-3 d-flex">
					<div class="image">
						<!--  <img src="img/collogo123.jpg" class="img-circle elevation-2" alt="User Image"> -->
						<img
							src=""
							 alt="Photo Not Available" title="User Photo"
							width="100px" height="100px">
					</div>
					<div class="info">
						<a href="#" class="d-block"></a>
						
					</div>
				</div>

				<!-- Sidebar Menu -->
				<nav class="mt-2">
					<ul class="nav nav-pills nav-sidebar flex-column"
						data-widget="treeview" role="menu" data-accordion="false">

						

<li class="nav-item">
    <a href="#" class="nav-link"
       style="background: #1e3934; font-weight: bold; color: white;">
        <i class="fas fa-tachometer-alt nav-icon"></i>
        <p>
            DASHBOARD <i class="right fas fa-angle-left"></i>
        </p>
    </a>

    <ul class="nav nav-treeview">
        <li class="nav-item" id="dashbordpag">
            <a href="#" class="nav-link">
                <i class="far fa-circle nav-icon"></i>
                <p>CALENDAR</p>
            </a>
        </li>

         </ul>
</li>

						

						

                <!-- Site Settings -->
               
            </ul>
      
				</nav>
				<!-- /.sidebar-menu -->
			</div>
			<!-- /.sidebar -->
		</aside>

		<!-- Content Wrapper. Contains page content -->
		<div id="pagemaincontent" class="content-wrapper"
			style="background-color: #e3d6bb;">
			<!-- Content Header (Page header) -->
			<div class="content-header">
				<div class="container-fluid">
					<div class="row mb-2">
						<div class="col-sm-6">
							<h1 class="m-0">Dashboard</h1>
						</div>
						<!-- /.col -->
						<!-- /.col -->
					</div>
					<!-- /.row -->
				</div>
				<!-- /.container-fluid -->
			</div>
			<!-- /.content-header -->

			<!-- Main content -->
			<section class="content">
				<!--  <div class="container-fluid"> -->
				<!-- Small boxes (Stat box) -->

				<!-- /.row -->

				<!-- </div> -->
				<!-- /.row (main row) -->
				<!-- /.container-fluid -->
			</section>
			<!-- /.content -->
			<div id="global-loader" class="loader-overlay">
				<div class="spinner-box">
					<i class="fa fa-spinner fa-spin" style="font-size: 42px;
    color: #007bff;"></i> 
					<p class="loading-text">Loading please wait...</p>
				</div>
			</div>
		</div>

		<footer class="main-footer">
			<strong>Copyright &copy; 2026-2027 <a href="http://mkjc.in/">MKJC</a>.
			</strong> All rights reserved. Made for MKJC.
			<div class="float-right d-none d-sm-inline-block">
				<b>Version</b> 0.0.8 (Alpha)
			</div>

		</footer>
	</div>
	<!-- ./wrapper -->

	<!-- jQuery -->
	<%-- <script
		src="<%=request.getContextPath()%>/assets/js/jquery/jquery.js"></script> --%>
	<script
		src="<%=request.getContextPath()%>/assets/js/jquery/jquery.min.js"></script>
	<!-- jQuery UI 1.11.4 -->
	<script
		src="<%=request.getContextPath()%>/assets/js/jquery-ui/jquery-ui.min.js"></script>
	<!-- Resolve conflict in jQuery UI tooltip with Bootstrap tooltip -->
	<script>
		$.widget.bridge('uibutton', $.ui.button)
	</script>
	<script
		src="<%=request.getContextPath()%>/assets/js/bootstrap.bundle.min.js"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/jquery.dataTables.min.js"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/dataTables.bootstrap4.min.js"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/dataTables.responsive.min.js"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/responsive.bootstrap4.min.js"></script>
	<!-- Tempusdominus Bootstrap 4 -->
	<script src="<%=request.getContextPath()%>/assets/js/moment.min.js"></script>
	<!-- <script src="https://www.gstatic.com/charts/loader.js"></script> -->
	<script
		src="<%=request.getContextPath()%>/assets/js/tempusdominus-bootstrap-4.min.js"></script>

	<!-- AdminLTE App -->
	<script src="<%=request.getContextPath()%>/assets/js/adminlte.js"></script>
	<!-- AdminLTE for demo purposes -->

	<script
		src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.js"
		type="text/javascript"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/jquery-validation/jquery.validate.min.js"
		type="text/javascript"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/jquery-validation/additional-methods.js"
		type="text/javascript"></script>
	<script
		src="<%=request.getContextPath()%>/assets/js/form-validation.js"
		type="text/javascript"></script>

	<script src="<%=request.getContextPath()%>/assets/js/client.js"
		type="text/javascript"></script>
		
		<script src="<%=request.getContextPath()%>/assets/calendar/js/main.min.js"></script>
	<script>
		var contextPath = "${pageContext.request.contextPath}";
	</script>




</body>

</html>
