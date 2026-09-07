<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>

<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>MKJC</title>

<!-- <style>
#calendar-scroll {
	width: 100%;
	height: 700px;
	overflow-x: auto;
	overflow-y: auto;
	border: 1px solid #ddd;
}

#calendar {
	min-width: 1000px;
	min-height: 650px;
}
</style> -->

</head>
<body class="hold-transition sidebar-mini">
	<div class="wrapper">

		<!-- Content Wrapper. Contains page content -->

		<section class="content">
			<div class="container-fluid">
				<div class="row">
					<div class="col-md-12">

						<!-- Bootstrap 4 / AdminLTE Card Container -->
						<div class="card card-primary">
							<div class="card-body p-0">
								<!-- THE CALENDAR TARGET -->
								<div id="calendar"></div>
							</div>
						</div>

					</div>
				</div>
			</div>
		</section>
	</div>
	<!-- 1. YOUR EXISTING JQUERY & BOOTSTRAP 4 SCRIPTS -->
	<script>
		// Wait for the DOM to load
		document.addEventListener('DOMContentLoaded', function() {

			// Select element using Vanilla JS
			var calendarEl = document.getElementById('calendar');

			// Initialize FullCalendar v6
			var calendar = new FullCalendar.Calendar(calendarEl, {
				initialView : 'dayGridMonth',
				themeSystem : 'bootstrap', // Tell FullCalendar to match Bootstrap styles
				headerToolbar : {
					left : 'prev,next today',
					center : 'title',
					right : 'dayGridMonth,timeGridWeek,timeGridDay'
				},
				events : [ {
					title : 'Servlet Meeting',
					start : '2026-09-15'
				} ]
			});

			calendar.render();
		});
	</script>

	<!-- <script>
		// Proof of side-by-side compatibility:
		// Your legacy jQuery code continues to run perfectly fine right here!
		$(document)
				.ready(
						function() {
							console
									.log("AdminLTE jQuery scripts are working alongside Vanilla JS FullCalendar!");
						});
	</script> -->
</body>
</html>
