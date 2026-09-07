
package com.mkjckendra.service.calendar;

import java.sql.Connection;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjckendra.bean.calendar.CalendarBean;
import com.mkjckendra.dao.calendar.CalendarDao;
import com.mkjckendra.dao.connection.DBConnection;
import com.mkjckendra.dao.connection.Manager.transaction.TransactionManager;

public class CalendarService {

    private static final Logger log =
            LogManager.getLogger(CalendarService.class);

    private CalendarDao nDao;

    private DBConnection db = new DBConnection();


    /*
     * ============================================================
     * CONSTRUCTOR
     * ============================================================
     */
    public CalendarService() {

        nDao = new CalendarDao();
    }


    /*
     * ============================================================
     * 1. GET SCHEDULE TYPES
     *
     * Table:
     * scheduletype
     * ============================================================
     */
    public List<CalendarBean> getScheduleTypes() {

        Connection con = null;

        try {

            log.info(
                "CalendarService : getScheduleTypes started"
            );

            con = db.getconnection();

            TransactionManager.begin(con);

            List<CalendarBean> list =
                    nDao.getScheduleTypes(con);

            TransactionManager.commit(con);

            return list;

        } catch (Exception e) {

            log.error(
                "Exception in getScheduleTypes()",
                e
            );

            TransactionManager.rollback(con);

            return null;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : getScheduleTypes completed"
            );
        }
    }


    /*
     * ============================================================
     * 2. COMBINED GET METHOD
     *
     * schedule_events
     *        +
     * scheduletype
     *
     * This is the main method for displaying calendar information.
     * ============================================================
     */
    public List<CalendarBean> getScheduleEventDetails(
            CalendarBean bean) {

        Connection con = null;

        try {

            log.info(
                "CalendarService : getScheduleEventDetails started"
            );

            con = db.getconnection();

            TransactionManager.begin(con);

            List<CalendarBean> list =
                    nDao.getScheduleEventDetails(
                        con,
                        bean
                    );

            TransactionManager.commit(con);

            log.info(
                "CalendarService : Combined schedule details retrieved. count={}",
                list != null ? list.size() : 0
            );

            return list;

        } catch (Exception e) {

            log.error(
                "Exception in getScheduleEventDetails()",
                e
            );

            TransactionManager.rollback(con);

            return null;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : getScheduleEventDetails completed"
            );
        }
    }


    /*
     * ============================================================
     * 3. GET SINGLE EVENT BY ID
     * ============================================================
     */
    public CalendarBean getScheduleEventById(
            String eventId) {

        Connection con = null;

        try {

            if (eventId == null ||
                eventId.trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Event ID is missing."
                );
            }

            log.info(
                "CalendarService : getScheduleEventById started. eventId={}",
                eventId
            );

            con = db.getconnection();

            TransactionManager.begin(con);

            CalendarBean bean =
                    nDao.getScheduleEventById(
                        con,
                        eventId
                    );

            TransactionManager.commit(con);

            return bean;

        } catch (Exception e) {

            log.error(
                "Exception in getScheduleEventById(). eventId="
                + eventId,
                e
            );

            TransactionManager.rollback(con);

            return null;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);
        }
    }


    /*
     * ============================================================
     * 4. INSERT SCHEDULE TYPE
     *
     * Table:
     * scheduletype
     * ============================================================
     */
    public CalendarBean addScheduleType(
            CalendarBean bean)
            throws Exception {

        Connection con = null;

        try {

            log.info(
                "CalendarService : addScheduleType started"
            );

            /*
             * Basic validation
             */
            if (bean == null) {

                throw new IllegalArgumentException(
                    "Schedule type details are empty."
                );
            }

            if (bean.getTypename() == null ||
                bean.getTypename().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Schedule type name is required."
                );
            }


            con = db.getconnection();

            TransactionManager.begin(con);


            /*
             * Check duplicate schedule type
             */
            boolean exists =
                    nDao.checkScheduleType(
                        con,
                        bean
                    );

            if (exists) {

                log.error(
                    "Schedule type already exists. typename={}",
                    bean.getTypename()
                );

                TransactionManager.rollback(con);

                throw new IllegalArgumentException(
                    "Schedule type already exists."
                );
            }


            /*
             * Insert
             */
            CalendarBean result =
                    nDao.insertScheduleType(
                        con,
                        bean
                    );

            if (result == null) {

                TransactionManager.rollback(con);

                throw new RuntimeException(
                    "Failed to create schedule type."
                );
            }


            TransactionManager.commit(con);

            log.info(
                "Schedule type added successfully. schid={}",
                result.getSchid()
            );

            return result;

        } catch (Exception e) {

            log.error(
                "Exception in addScheduleType()",
                e
            );

            TransactionManager.rollback(con);

            throw e;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : addScheduleType completed"
            );
        }
    }


    /*
     * ============================================================
     * 5. INSERT SCHEDULE EVENT
     *
     * Table:
     * schedule_events
     * ============================================================
     */
    public CalendarBean addScheduleEvent(
            CalendarBean bean)
            throws Exception {

        Connection con = null;

        try {

            log.info(
                "CalendarService : addScheduleEvent started"
            );


            /*
             * Basic validation
             */
            if (bean == null) {

                throw new IllegalArgumentException(
                    "Schedule event details are empty."
                );
            }


            if (bean.getSchid() == null ||
                bean.getSchid().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Schedule type is required."
                );
            }


            if (bean.getTitle() == null ||
                bean.getTitle().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Event title is required."
                );
            }


            if (bean.getStartdate() == null ||
                bean.getStartdate().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Start date is required."
                );
            }


            con = db.getconnection();

            TransactionManager.begin(con);


            /*
             * Check duplicate event
             */
            boolean exists =
                    nDao.checkScheduleEvent(
                        con,
                        bean
                    );

            if (exists) {

                log.error(
                    "Schedule event already exists. title={}",
                    bean.getTitle()
                );

                TransactionManager.rollback(con);

                throw new IllegalArgumentException(
                    "Schedule event already exists."
                );
            }


            /*
             * Insert event
             */
            CalendarBean result =
                    nDao.insertScheduleEvent(
                        con,
                        bean
                    );

            if (result == null) {

                TransactionManager.rollback(con);

                throw new RuntimeException(
                    "Failed to create schedule event."
                );
            }


            TransactionManager.commit(con);

            log.info(
                "Schedule event added successfully. eventId={}",
                result.getEventId()
            );

            return result;

        } catch (Exception e) {

            log.error(
                "Exception in addScheduleEvent()",
                e
            );

            TransactionManager.rollback(con);

            throw e;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : addScheduleEvent completed"
            );
        }
    }


    /*
     * ============================================================
     * 6. UPDATE SCHEDULE TYPE
     *
     * Table:
     * scheduletype
     * ============================================================
     */
    public boolean updateScheduleType(
            CalendarBean bean)
            throws Exception {

        Connection con = null;

        try {

            log.info(
                "CalendarService : updateScheduleType started"
            );


            if (bean == null) {

                throw new IllegalArgumentException(
                    "Schedule type details are empty."
                );
            }


            if (bean.getSchid() == null ||
                bean.getSchid().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Schedule ID is missing."
                );
            }


            if (bean.getTypename() == null ||
                bean.getTypename().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Schedule type name is required."
                );
            }


            con = db.getconnection();

            TransactionManager.begin(con);


            /*
             * Update
             */
            boolean updated =
                    nDao.updateScheduleType(
                        con,
                        bean
                    );

            if (!updated) {

                TransactionManager.rollback(con);

                throw new RuntimeException(
                    "Failed to update schedule type."
                );
            }


            TransactionManager.commit(con);

            log.info(
                "Schedule type updated successfully. schid={}",
                bean.getSchid()
            );

            return true;

        } catch (Exception e) {

            log.error(
                "Exception in updateScheduleType(). schid="
                + (bean != null ? bean.getSchid() : null),
                e
            );

            TransactionManager.rollback(con);

            throw e;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : updateScheduleType completed"
            );
        }
    }


    /*
     * ============================================================
     * 7. UPDATE SCHEDULE EVENT
     *
     * Table:
     * schedule_events
     * ============================================================
     */
    public boolean updateScheduleEvent(
            CalendarBean bean)
            throws Exception {

        Connection con = null;

        try {

            log.info(
                "CalendarService : updateScheduleEvent started"
            );


            if (bean == null) {

                throw new IllegalArgumentException(
                    "Schedule event details are empty."
                );
            }


            if (bean.getEventId() == null ||
                bean.getEventId().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Event ID is missing."
                );
            }


            if (bean.getSchid() == null ||
                bean.getSchid().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Schedule type is required."
                );
            }


            if (bean.getTitle() == null ||
                bean.getTitle().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Event title is required."
                );
            }


            if (bean.getStartdate() == null ||
                bean.getStartdate().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Start date is required."
                );
            }


            con = db.getconnection();

            TransactionManager.begin(con);


            /*
             * Check duplicate event excluding
             * current event ID.
             */
            boolean exists =
                    nDao.checkScheduleEventForUpdate(
                        con,
                        bean
                    );

            if (exists) {

                log.error(
                    "Another schedule event already exists. title={}",
                    bean.getTitle()
                );

                TransactionManager.rollback(con);

                throw new IllegalArgumentException(
                    "Another schedule event already exists."
                );
            }


            /*
             * Update
             */
            boolean updated =
                    nDao.updateScheduleEvent(
                        con,
                        bean
                    );

            if (!updated) {

                TransactionManager.rollback(con);

                throw new RuntimeException(
                    "Failed to update schedule event."
                );
            }


            TransactionManager.commit(con);

            log.info(
                "Schedule event updated successfully. eventId={}",
                bean.getEventId()
            );

            return true;

        } catch (Exception e) {

            log.error(
                "Exception in updateScheduleEvent(). eventId="
                + (bean != null ? bean.getEventId() : null),
                e
            );

            TransactionManager.rollback(con);

            throw e;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : updateScheduleEvent completed"
            );
        }
    }


    /*
     * ============================================================
     * 8. DELETE SCHEDULE EVENT
     *
     * Table:
     * schedule_events
     * ============================================================
     */
    public boolean deleteScheduleEvent(
            String eventId)
            throws Exception {

        Connection con = null;

        try {

            log.info(
                "CalendarService : deleteScheduleEvent started. eventId={}",
                eventId
            );


            if (eventId == null ||
                eventId.trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Event ID is missing."
                );
            }


            con = db.getconnection();

            TransactionManager.begin(con);


            boolean deleted =
                    nDao.deleteScheduleEvent(
                        con,
                        eventId
                    );

            if (!deleted) {

                TransactionManager.rollback(con);

                throw new RuntimeException(
                    "Failed to delete schedule event."
                );
            }


            TransactionManager.commit(con);

            log.info(
                "Schedule event deleted successfully. eventId={}",
                eventId
            );

            return true;

        } catch (Exception e) {

            log.error(
                "Exception in deleteScheduleEvent(). eventId="
                + eventId,
                e
            );

            TransactionManager.rollback(con);

            throw e;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : deleteScheduleEvent completed"
            );
        }
    }


    /*
     * ============================================================
     * 9. DELETE SCHEDULE TYPE
     *
     * IMPORTANT:
     *
     * scheduletype
     *       ↓
     * schedule_events
     *
     * ON DELETE CASCADE
     *
     * Therefore deleting a schedule type also deletes
     * all schedule_events having the same schid.
     * ============================================================
     */
    public boolean deleteScheduleType(
            String schid)
            throws Exception {

        Connection con = null;

        try {

            log.info(
                "CalendarService : deleteScheduleType started. schid={}",
                schid
            );


            if (schid == null ||
                schid.trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Schedule ID is missing."
                );
            }


            con = db.getconnection();

            TransactionManager.begin(con);


            boolean deleted =
                    nDao.deleteScheduleType(
                        con,
                        schid
                    );

            if (!deleted) {

                TransactionManager.rollback(con);

                throw new RuntimeException(
                    "Failed to delete schedule type."
                );
            }


            TransactionManager.commit(con);

            log.info(
                "Schedule type deleted successfully. schid={}",
                schid
            );

            return true;

        } catch (Exception e) {

            log.error(
                "Exception in deleteScheduleType(). schid="
                + schid,
                e
            );

            TransactionManager.rollback(con);

            throw e;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : deleteScheduleType completed"
            );
        }
    }


    /*
     * ============================================================
     * 10. GET ACTIVE EVENTS
     *
     * Used by FullCalendar.
     * ============================================================
     */
    public List<CalendarBean> getActiveScheduleEvents() {

        Connection con = null;

        try {

            log.info(
                "CalendarService : getActiveScheduleEvents started"
            );

            con = db.getconnection();

            TransactionManager.begin(con);

            List<CalendarBean> list =
                    nDao.getActiveScheduleEvents(con);

            TransactionManager.commit(con);

            return list;

        } catch (Exception e) {

            log.error(
                "Exception in getActiveScheduleEvents()",
                e
            );

            TransactionManager.rollback(con);

            return null;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : getActiveScheduleEvents completed"
            );
        }
    }

   
    public CalendarBean addScheduleTypeAndEvent(CalendarBean bean) {

        Connection con = null;

        try {

            /*
             * =====================================================
             * VALIDATION
             * =====================================================
             */

            if (bean == null) {
                throw new IllegalArgumentException(
                        "Schedule details are missing.");
            }

            if (bean.getTypename() == null
                    || bean.getTypename().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Schedule type is required.");
            }

            if (bean.getTitle() == null
                    || bean.getTitle().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Event title is required.");
            }

            if (bean.getStartdate() == null
                    || bean.getStartdate().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Start date is required.");
            }

            if (bean.getEnddate() == null
                    || bean.getEnddate().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "End date is required.");
            }


            /*
             * =====================================================
             * GET CONNECTION
             * =====================================================
             */

            con = db.getconnection();

            TransactionManager.begin(con);


            /*
             * =====================================================
             * CHECK DUPLICATE SCHEDULE TYPE
             *
             * DAO returns BOOLEAN
             * =====================================================
             */

            boolean typeExists =
                    nDao.checkScheduleType(con, bean);

            if (typeExists) {

                log.warn(
                        "Schedule type already exists: {}",
                        bean.getTypename());

                TransactionManager.rollback(con);

                return null;
            }


            /*
             * =====================================================
             * INSERT SCHEDULE TYPE
             *
             * DAO returns CalendarBean
             * containing generated schid
             * =====================================================
             */

            CalendarBean typeResult =
                    nDao.insertScheduleType(con, bean);

            if (typeResult == null
                    || typeResult.getSchid() == null
                    || typeResult.getSchid().trim().isEmpty()) {

                log.error(
                        "Failed to insert schedule type.");

                TransactionManager.rollback(con);

                return null;
            }


            /*
             * =====================================================
             * SET GENERATED SCHID
             * =====================================================
             */

            bean.setSchid(
                    typeResult.getSchid());


            log.info(
                    "Schedule type inserted successfully. schid={}",
                    bean.getSchid());


            /*
             * =====================================================
             * CHECK DUPLICATE EVENT
             *
             * DAO returns BOOLEAN
             * =====================================================
             */

            boolean eventExists =
                    nDao.checkScheduleEvent(con, bean);

            if (eventExists) {

                log.warn(
                        "Schedule event already exists. "
                        + "schid={}, title={}",
                        bean.getSchid(),
                        bean.getTitle());

                /*
                 * IMPORTANT:
                 *
                 * The schedule type was already inserted
                 * in this transaction.
                 *
                 * Rollback removes it too.
                 */

                TransactionManager.rollback(con);

                return null;
            }


            /*
             * =====================================================
             * INSERT EVENT
             * =====================================================
             */

            CalendarBean eventResult =
                    nDao.insertScheduleEvent(con, bean);

            if (eventResult == null) {

                log.error(
                        "Failed to insert schedule event.");

                TransactionManager.rollback(con);

                return null;
            }


            /*
             * =====================================================
             * SUCCESS
             * =====================================================
             */

            TransactionManager.commit(con);

            log.info(
                    "Schedule type and event inserted successfully. "
                    + "schid={}, eventId={}",
                    bean.getSchid(),
                    eventResult.getEventId());


            /*
             * Keep generated event ID in same bean
             */

            bean.setEventId(
                    eventResult.getEventId());


            return bean;


        } catch (IllegalArgumentException e) {

            log.warn(
                    "Invalid calendar data: {}",
                    e.getMessage(),
                    e);

            if (con != null) {
                TransactionManager.rollback(con);
            }

            throw e;


        } catch (Exception e) {

            log.error(
                    "Error while adding schedule type and event.",
                    e);

            if (con != null) {
                TransactionManager.rollback(con);
            }

            return null;


        } finally {

            if (con != null) {

                TransactionManager.end(con);

                db.closeConnection(con);
            }
        }
    }
    

    

    
    
    public List<CalendarBean> getScheduleEventsByDateRange(
            String startDate,
            String endDate) {

        Connection con = null;

        try {

            if (startDate == null ||
                startDate.trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Start date is missing."
                );
            }

            if (endDate == null ||
                endDate.trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "End date is missing."
                );
            }


            log.info(
                "CalendarService : getScheduleEventsByDateRange started. "
                + "startDate={}, endDate={}",
                startDate,
                endDate
            );


            con = db.getconnection();

            TransactionManager.begin(con);

            List<CalendarBean> list =
                    nDao.getScheduleEventsByDateRange(
                        con,
                        startDate,
                        endDate
                    );

            TransactionManager.commit(con);

            return list;

        } catch (Exception e) {

            log.error(
                "Exception in getScheduleEventsByDateRange()",
                e
            );

            TransactionManager.rollback(con);

            return null;

        } finally {

            TransactionManager.end(con);

            db.closeConnection(con);

            log.info(
                "CalendarService : getScheduleEventsByDateRange completed"
            );
        }
    }
    
}

