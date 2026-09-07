
package com.mkjckendra.controller.calendar;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;
import com.mkjckendra.bean.calendar.CalendarBean;
import com.mkjckendra.service.calendar.CalendarService;

@WebServlet("/GetCalendarDetails")
public class GetCalendarDetails extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(GetCalendarDetails.class);


    public GetCalendarDetails() {
        super();
    }


    /**
     * ==========================================================
     * GET
     * ==========================================================
     */
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType(
                "application/json");

        response.setCharacterEncoding(
                "UTF-8");

        Gson gson =
                new Gson();

        try {

            /*
             * ==================================================
             * GET REQUEST PARAMETERS
             * ==================================================
             */

            String eventId =
                    request.getParameter("eventId");

            String schid =
                    request.getParameter("schid");

            String status =
                    request.getParameter("status");

            String targetaudi =
                    request.getParameter("targetaudi");


            /*
             * ==================================================
             * CREATE BEAN
             * ==================================================
             */

            CalendarBean bean =
                    new CalendarBean();

            bean.setEventId(
                    eventId);

            bean.setSchid(
                    schid);

            bean.setStatus(
                    status);

            bean.setTargetaudi(
                    targetaudi);


            /*
             * ==================================================
             * SERVICE
             * ==================================================
             */

            CalendarService service =
                    new CalendarService();

            List<CalendarBean> listvalue =
                    service.getScheduleEventDetails(
                            bean);


            /*
             * ==================================================
             * JSON
             * ==================================================
             */

            String jsonOutput =
                    gson.toJson(listvalue);


            response.getWriter().write(
                    jsonOutput);


            log.info(
                    "Successfully returned {} calendar "
                    + "records as JSON.",
                    listvalue.size());


        } catch (NumberFormatException e) {

            log.warn(
                    "Invalid numeric parameter for calendar request.",
                    e);

            response.setStatus(
                    HttpServletResponse.SC_BAD_REQUEST);

            response.getWriter().write(
                    gson.toJson(
                            "Invalid eventId or schid."));


        } catch (Exception e) {

            log.error(
                    "Unexpected error fetching calendar details "
                    + "for AJAX: "
                    + e.getMessage(),
                    e);

            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            response.getWriter().write(
                    gson.toJson(
                            "An unexpected error occurred."));
        }
    }


    /**
     * ==========================================================
     * POST
     *
     * Allows POST requests to work the same way as GET.
     * ==========================================================
     */
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(
                request,
                response);
    }
}
