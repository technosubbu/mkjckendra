
package com.mkjckendra.controller.calendar;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjckendra.bean.calendar.CalendarBean;
import com.mkjckendra.service.calendar.CalendarService;

@WebServlet("/AddCalendarDetails")
public class AddCalendarDetails extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(AddCalendarDetails.class);

    private static final String JSP_PATH =
            "/WEB-INF/portal/calendar.jsp";

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(JSP_PATH);

        HttpSession sessionobj=request.getSession(false);
        String settedusername=(sessionobj!=null)?
        		(String)sessionobj.getAttribute("username")
        		:"unknownUser";
        System.out.println("calen user "+settedusername);
        try {

            /*
             * ==============================================
             * SCHEDULE TYPE
             * ==============================================
             */

            String typename =
                    request.getParameter("schtypename");

            String typedescription =
                    request.getParameter("schdescription");


            /*
             * ==============================================
             * EVENT
             * ==============================================
             */

            String title =
                    request.getParameter("eventtitle");

            String targetaudi =
                    request.getParameter("targetaudi");

            String startdate =
                    request.getParameter("startdate");

            String enddate =
                    request.getParameter("enddate");

            String starttime =
                    request.getParameter("starttime");

            String endtime =
                    request.getParameter("endtime");

            String eventdescription =
                    request.getParameter("eventdescription");


            /*
             * ==============================================
             * VALIDATION
             * ==============================================
             */

            if (typename == null
                    || typename.trim().isEmpty()) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Enter appropriate schedule type.");

                dispatcher.forward(request, response);
                return;
            }

            if (title == null
                    || title.trim().isEmpty()) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Enter event title.");

                dispatcher.forward(request, response);
                return;
            }

            if (startdate == null
                    || startdate.trim().isEmpty()) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Select start date.");

                dispatcher.forward(request, response);
                return;
            }

            if (enddate == null
                    || enddate.trim().isEmpty()) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Select end date.");

                dispatcher.forward(request, response);
                return;
            }


            /*
             * ==============================================
             * CREATE BEAN
             * ==============================================
             */

            CalendarBean bean =
                    new CalendarBean();

            /*
             * Schedule Type
             */
            bean.setTypename(
                    typename.trim());

            bean.setDescription(
                    typedescription);

            /*
             * Event
             */
            bean.setTitle(
                    title.trim());

            bean.setTargetaudi(
                    targetaudi);

            bean.setStartdate(
                    startdate);

            bean.setEnddate(
                    enddate);

            bean.setStarttime(
                    starttime);

            bean.setEndtime(
                    endtime);

            /*
             * If you use only one description
             * field in CalendarBean, use event
             * description here.
             */
            if (eventdescription != null
                    && !eventdescription.trim().isEmpty()) {

                bean.setDescription(
                        eventdescription.trim());
            }

			/*
			 * bean.setUsername( username);
			 */

            bean.setStatus(
                    "active");

            bean.setCreatedat(
                    null);
            bean.setUsername(settedusername);
            System.out.println("username "+settedusername);
            /*
             * ==============================================
             * SERVICE
             * ==============================================
             */

            CalendarService service =
                    new CalendarService();

            CalendarBean result =
                    service.addScheduleTypeAndEvent(bean);


            /*
             * ==============================================
             * RESULT
             * ==============================================
             */

            if (result == null) {

                request.getSession().setAttribute(
                        "errorMessage",
                        "Schedule type or event already exists, "
                        + "or the data could not be saved.");

                dispatcher.forward(request, response);
                return;
            }


            /*
             * ==============================================
             * SUCCESS
             * ==============================================
             */

            request.getSession().setAttribute(
                    "successMessage",
                    "Schedule and event added successfully.");

            dispatcher.forward(request, response);

        } catch (IllegalArgumentException e) {

            log.warn(
                    "Invalid calendar data: {}",
                    e.getMessage(),
                    e);

            request.getSession().setAttribute(
                    "errorMessage",
                    e.getMessage());

            dispatcher.forward(request, response);

        } catch (Exception e) {

            log.error(
                    "Unexpected error while adding calendar details.",
                    e);

            request.getSession().setAttribute(
                    "errorMessage",
                    "An unexpected error occurred. "
                    + "Please contact support.");

            dispatcher.forward(request, response);
        }
    }
}
