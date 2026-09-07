


function showAlert(msg) {
	$('#alertBox').text(msg).fadeIn();
	setTimeout(() => { $('#alertBox').fadeOut(); }, 4000);
}
//alert box ends
$(document).ready(function() {
	var alertBox = $('#alertContainer .alert');
	if (alertBox.length) {
		$('html, body').animate({
			scrollTop: alertBox.first().offset().top - 100
		}, 500);
	}
});
//STATUS COLOUR CODE 
$(document).ready(function() {
	applyStatusColor();
});

$('form.submit-once').submit(function(e) {
	if ($(this).hasClass('form-submitted')) {
		e.preventDefault();
		return;
	}
	$(this).addClass('form-submitted');
});


//number only allowed
function isNumberKey(evt) {
	var charCode = (evt.which) ? evt.which : event.keyCode;
	if ((charCode < 48 || charCode > 57))
		return false;

	return true;
}

//end



$("#scrolltobtn").click(function() {
	$("html, body").animate({ scrollTop: 0 }, "slow");
	return false;
});

$("#topofthetable").click(function() {
	// $("html,body,table,tbody").animate({ scrollTop: 0 }, "slow");
	$('tbody#tobodyid').animate({ scrollTop: 0 }, "slow");
	return false;
});

// number only allowed delete and space bar
function alphaOnly(event) {
	var key = event.keyCode;
	return ((key >= 65 && key <= 90) || key == 8);
};



var res = {
	loader: $('<div />', { class: 'loadingimage' }),
	container: $('.loadingimage')
}


/* $(document).ready(function(){ */
setInterval('updateClock()', 1000);
/*
 * });
 */



function updateClock() {
	var currentTime = new Date();
	var currentHours = currentTime.getHours();
	var currentMinutes = currentTime.getMinutes();
	var currentSeconds = currentTime.getSeconds();

	// Pad the minutes and seconds with leading zeros, if required
	currentMinutes = (currentMinutes < 10 ? "0" : "") + currentMinutes;
	currentSeconds = (currentSeconds < 10 ? "0" : "") + currentSeconds;

	// Choose either "AM" or "PM" as appropriate
	var timeOfDay = (currentHours < 12) ? "AM" : "PM";

	// Convert the hours component to 12-hour format if needed
	currentHours = (currentHours > 12) ? currentHours - 12 : currentHours;

	// Convert an hours component of "0" to "12"
	currentHours = (currentHours == 0) ? 12 : currentHours;

	// Compose the string for display
	var currentTimeString = currentHours + ":" + currentMinutes + ":" + currentSeconds + " " + timeOfDay;


	$("#clock").html(currentTimeString);
}


function blinkme(selector) {
	$(selector).fadeOut('slow', function() {
		$(this).fadeIn('slow', function() {
			blinkme(this);

		})

	})
}
blinkme('.blinkme');

/* common search button */
$(document).ready(function() {
	$("#inputvalue").on("keyup", function() {
		var value = $(this).val().toLowerCase();
		$("#tbodyid tr").filter(function() {
			$(this).toggle($(this).text().toLowerCase().indexOf(value) > -1)
		});
	});
});



// Check all Checkboxes
$("#checkall").click(function() {
	$('input:checkbox').not(this).prop('checked', this.checked);
});

// department status colour change
$("td span:contains('inactive')").each(function() {
	$(this).html($(this).html().replace("inactive", "<span class='badge bg-danger badge-pill'>not in use</span>"));
});



$("td span:contains('active')").each(function() {
	$(this).html($(this).html().replace("active", "<span class='badge bg-success badge-pill'>active</span>"));
});

$("td span:contains('present')").each(function() {
	$(this).html($(this).html().replace("present", "<span class='badge bg-success badge-pill'>present</span>"));
});





$("td span:contains('absent')").each(function() {
	$(this).html($(this).html().replace("absent", "<span class='badge bg-danger badge-pill'>absent</span>"));
});



$("td span:contains('current')").each(function() {
	$(this).html($(this).html().replace("current", "<span class='badge badge-success badge-pill'>current</span>"));
});

$("td span:contains('hold')").each(function() {
	$(this).html($(this).html().replace("hold", "<span class='badge badge-danger badge-pill'>hold</span>"));
});

$("td span:contains('released')").each(function() {
	$(this).html($(this).html().replace("released", "<span class='badge badge-warning badge-pill'>released</span>"));
});

$("td span:contains('previous')").each(function() {
	$(this).html($(this).html().replace("previous", "<span class='badge badge-info badge-pill'>previous</span>"));
});

$("td span:contains('applied')").each(function() {
	$(this).html($(this).html().replace("applied", "<span class='badge badge-info badge-pill'>applied</span>"));
});

$("td span:contains('rejected')").each(function() {
	$(this).html($(this).html().replace("rejected", "<span class='badge badge-danger badge-pill'>rejected</span>"));
});

$("td span:contains('approved')").each(function() {
	$(this).html($(this).html().replace("approved", "<span class='badge badge-success badge-pill'>approved</span>"));
});

$("td span:contains('break')").each(function() {
	$(this).html($(this).html().replace("break", "<span class='badge badge-info badge-pill'>break</span>"));
});


$("td span:contains('COMPLETE')").each(function() {
	$(this).html($(this).html().replace("COMPLETE", "<span class='badge badge-success badge-pill'>COMPLETE</span>"));
});
$(function() {
	$("span:contains('**')").css('color', 'red');
});
$("td span:contains('UNPAID')").each(function() {
	$(this).html($(this).html().replace("UNPAID", "<span class='badge badge-danger badge-pill'>UNPAID</span>"));
});

$("td span:contains('PENDING')").each(function() {
	$(this).html($(this).html().replace("PENDING", "<span class='badge badge-warning badge-pill'>PENDING</span>"));
});

// for alert box for departments page
$(document).ready(function() {
	$("#success-alert").fadeTo(500, 1).delay(10000).slideUp(1000, function() {
		$(this).remove();
	});
});


$(document).ready(function() {
	$("#warning-alert").fadeTo(500, 1).delay(10000).slideUp(1000, function() {
		$(this).remove();
	});
});


$(document).ready(function() {
	$("#info-alert").fadeTo(500, 1).delay(10000).slideUp(1000, function() {
		$(this).remove();
	});
});



$(document).ready(function() {
	$("#danger-alert").fadeTo(500, 1).delay(10000).slideUp(1000, function() {
		$(this).remove();
	});
});
var appCtx = "<%= request.getContextPath() %>";
// department page



$(document).ready(function() {
	var table = $('#dataTable').DataTable();

});
$('#dataTable').DataTable({
	paging: false,
	/*
	  * ordering: true, info: true,
	  */

})
$('#stunamevalues').DataTable({
	paging: false,
	ordering: true,
	info: true,

})
$('#secsparevalues').DataTable({
	paging: false,
	ordering: true,
	info: true,

})

$(document).ready(function() {
	var loaderTemplate = $('#global-loader').outerHTML || $('#global-loader')[0].outerHTML;
	$(document).ajaxStart(function() {
		if ($('#global-loader').length === 0) {
			$('.content-wrapper').append(loaderTemplate);
		}
		$('#global-loader').css('display', 'flex');
	});

	$(document).ajaxStop(function() {
		$('#global-loader').hide();
	});

});


$(document).ready(function() {

	// Prevent duplicate click handlers
	$(document)
		.off("click", "#dashbordpag")
		.on("click", "#dashbordpag", function(e) {

			e.preventDefault();

			$.ajax({

				url: contextPath + "/JSPFileHandler",

				type: "GET",

				data: {
					page: "calendar"
				},

				dataType: "html",

				success: function(result) {

					$(".content-wrapper").html(result);

					loadCalendar();
				},

				error: function(xhr, status, error) {

					console.error(
						"JSPFileHandler Error:",
						xhr.status,
						error
					);

					console.error(xhr.responseText);

					if (xhr.status === 403) {

						alert(
							"Security Error: You are not authorized."
						);

					} else if (xhr.status === 404) {

						alert(
							"Error: The requested page could not be found."
						);

					} else {

						alert(
							"An unexpected error occurred. Please try again."
						);
					}
				}
			});
		});
});


/*
 * ============================================================
 * FULLCALENDAR INSTANCE
 * ============================================================
 */

var calendarInstance = null;


/*
 * ============================================================
 * LOAD CALENDAR
 * ============================================================
 */

function loadCalendar() {

	var calendarElement =
		document.getElementById("calendar");


	/*
	 * ----------------------------------------------------------
	 * CHECK CALENDAR ELEMENT
	 * ----------------------------------------------------------
	 */

	if (!calendarElement) {

		console.log(
			"Calendar element not found."
		);

		return;
	}


	/*
	 * ----------------------------------------------------------
	 * CHECK FULLCALENDAR
	 * ----------------------------------------------------------
	 */

	if (typeof FullCalendar === "undefined") {

		console.error(
			"FullCalendar library is not loaded."
		);

		return;
	}


	/*
	 * ----------------------------------------------------------
	 * DESTROY PREVIOUS CALENDAR
	 * ----------------------------------------------------------
	 */

	if (calendarInstance !== null) {

		try {

			calendarInstance.destroy();

		} catch (e) {

			console.error(
				"Error destroying previous calendar:",
				e
			);
		}

		calendarInstance = null;
	}


	/*
	 * ==========================================================
	 * CREATE FULLCALENDAR
	 * ==========================================================
	 */

	var calendar =
		new FullCalendar.Calendar(
			calendarElement,
			{

				/*
				 * ------------------------------------------------
				 * VIEW
				 * ------------------------------------------------
				 */

				initialView:
					"dayGridMonth",


				/*
				 * ------------------------------------------------
				 * HEIGHT
				 * ------------------------------------------------
				 */

				height:
					"700px",


				/*
				 * ------------------------------------------------
				 * HEADER
				 * ------------------------------------------------
				 */

				headerToolbar: {

					left:
						"prev,next today",

					center:
						"title",

					right:
						"dayGridMonth,timeGridWeek,timeGridDay,listWeek"
				},


				/*
				 * ------------------------------------------------
				 * BUTTON TEXT
				 * ------------------------------------------------
				 */

				buttonText: {

					today:
						"Today",

					month:
						"Month",

					week:
						"Week",

					day:
						"Day",

					list:
						"List"
				},


				/*
				 * ------------------------------------------------
				 * OPTIONS
				 * ------------------------------------------------
				 */

				navLinks:
					true,

				editable:
					true,

				selectable:
					true,

				dayMaxEvents:
					true,


				/*
				 * =================================================
				 * EVENTS FROM DATABASE
				 *
				 * IMPORTANT:
				 * No dummy events here.
				 * =================================================
				 */

				events: function(
					fetchInfo,
					successCallback,
					failureCallback
				) {

					console.log(
						"Loading calendar data..."
					);


					$.ajax({

						url:
							contextPath +
							"/GetCalendarDetails",

						type:
							"GET",

						data: {

							status:
								"active"
						},

						dataType:
							"json",


						success: function(data) {

							console.log(
								"Database calendar data:",
								data
							);


							/*
							 * --------------------------------------
							 * CHECK RESPONSE
							 * --------------------------------------
							 */

							if (!Array.isArray(data)) {

								console.error(
									"Invalid calendar response:",
									data
								);

								failureCallback(
									"Invalid server response."
								);

								return;
							}


							/*
							 * --------------------------------------
							 * CONVERT DATABASE DATA
							 * TO FULLCALENDAR EVENTS
							 * --------------------------------------
							 */

							var events =
								data.map(function(item) {

									/*
									 * --------------------------------
									 * DATE + TIME
									 * --------------------------------
									 */

									var startDate =
										item.startdate;

									var endDate =
										item.enddate;


									var startTime =
										item.starttime;

									var endTime =
										item.endtime;


									/*
									 * --------------------------------
									 * DETERMINE ALL DAY
									 * --------------------------------
									 */

									var allDay =
										!startTime ||
										startTime === "" ||
										startTime === "00:00:00";


									/*
									 * --------------------------------
									 * CREATE START
									 * --------------------------------
									 */

									var start;

									if (allDay) {

										start =
											startDate;

									} else {

										start =
											startDate +
											"T" +
											startTime;
									}


									/*
									 * --------------------------------
									 * CREATE END
									 * --------------------------------
									 */

									var end =
										null;

									if (endDate) {

										if (allDay) {

											/*
											 * FullCalendar all-day
											 * end date is exclusive.
											 *
											 * We will handle this
											 * separately below.
											 */
											end =
												endDate;

										} else if (endTime) {

											end =
												endDate +
												"T" +
												endTime;
										}
									}


									/*
									 * --------------------------------
									 * RETURN FULLCALENDAR EVENT
									 * --------------------------------
									 */

									return {

										id:
											String(
												item.eventId
											),

										title:
											item.title,

										start:
											start,

										end:
											end,

										allDay:
											allDay,


										/*
										 * --------------------------------
										 * EVENT DISPLAY
										 * --------------------------------
										 */

										backgroundColor:
											getCalendarColor(
												item.typename
											),

										borderColor:
											getCalendarColor(
												item.typename
											),


										/*
										 * --------------------------------
										 * KEEP COMPLETE DATABASE DATA
										 * --------------------------------
										 */

										extendedProps: {

											schid:
												item.schid,

											typename:
												item.typename,

											typedescription:
												item.typedescription,

											typestatus:
												item.typestatus,

											typecreatedat:
												item.typecreatedat,

											targetaudi:
												item.targetaudi,

											startdate:
												item.startdate,

											enddate:
												item.enddate,

											starttime:
												item.starttime,

											endtime:
												item.endtime,

											description:
												item.description,

											status:
												item.status,

											createdat:
												item.createdat,
												
												place:item.place
										}
									};
								});


							console.log(
								"FullCalendar events:",
								events
							);


							/*
							 * --------------------------------------
							 * SEND TO FULLCALENDAR
							 * --------------------------------------
							 */

							successCallback(
								events
							);
						},


						error: function(
							xhr,
							status,
							error
						) {

							console.error(
								"GetCalendarDetails Error:",
								xhr.status,
								error
							);

							console.error(
								xhr.responseText
							);


							failureCallback(
								error
							);
						}
					});
				},


				/*
				 * =================================================
				 * DATE CLICK
				 * =================================================
				 */

				dateClick: function(info) {

					console.log(
						"Date clicked:",
						info.dateStr
					);


					alert(
						"Selected Date:\n" +
						info.dateStr
					);
				},


				/*
				 * =================================================
				 * EVENT CLICK
				 * =================================================
				 */

				eventClick: function(info) {

					var event =
						info.event;


					var props =
						event.extendedProps;


					console.log(
						"Complete event:",
						event
					);


					console.log(
						"Database data:",
						props
					);


					alert(

						"Event: " +
						event.title +

						"\n\n" +

						"Schedule Type: " +
						(props.typename || "") +

						"\n\n" +
						
						"Place: " +
												(props.place || "") +

												"\n\n" +
						

						"Target Audience: " +
						(props.targetaudi || "") +

						"\n\n" +

						"Start: " +
						(props.startdate || "") +
						" " +
						(props.starttime || "") +

						"\n\n" +

						"End: " +
						(props.enddate || "") +
						" " +
						(props.endtime || "") +

						"\n\n" +

						"Description: " +
						(props.description || "")
					);
				},


				/*
				 * =================================================
				 * EVENT DROP
				 * =================================================
				 */

				eventDrop: function(info) {

					console.log(
						"Event moved:",
						info.event.id,
						info.event.start
					);


					alert(
						"Event moved:\n" +
						info.event.title
					);
				},


				/*
				 * =================================================
				 * EVENT RESIZE
				 * =================================================
				 */

				eventResize: function(info) {

					console.log(
						"Event resized:",
						info.event.id
					);


					alert(
						"Event resized:\n" +
						info.event.title
					);
				},


				/*
				 * =================================================
				 * SELECT
				 * =================================================
				 */

				select: function(info) {

					console.log(
						"Selected start:",
						info.startStr
					);

					console.log(
						"Selected end:",
						info.endStr
					);


					alert(

						"Selected:\n" +

						info.startStr +

						"\nTo:\n" +

						info.endStr
					);
				}
			}
		);


	/*
	 * ==========================================================
	 * RENDER
	 * ==========================================================
	 */

	calendar.render();


	calendarInstance =
		calendar;
}


/*
 * ============================================================
 * CALENDAR TYPE COLOR
 * ============================================================
 *
 * You can change these later.
 * ============================================================
 */

function getCalendarColor(typeName) {

	if (!typeName) {

		return "#007bff";
	}


	var type =
		typeName.toLowerCase();


	if (type.indexOf("meeting") !== -1) {

		return "#007bff";
	}


	if (type.indexOf("holiday") !== -1) {

		return "#ffc107";
	}


	if (type.indexOf("training") !== -1) {

		return "#20c997";
	}


	if (type.indexOf("maintenance") !== -1) {

		return "#343a40";
	}


	if (type.indexOf("review") !== -1) {

		return "#17a2b8";
	}


	return "#6f42c1";
}

