package com.mkjckendra.dao.calendar;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjckendra.bean.calendar.CalendarBean;
import com.mkjckendra.dao.connection.basedao.BaseDAO;

public class CalendarDao extends BaseDAO {

	private static final Logger log = LogManager.getLogger(CalendarDao.class);

	/*
	 * ============================================================ 1. GET ALL
	 * SCHEDULE TYPES ============================================================
	 */
	public List<CalendarBean> getScheduleTypes(Connection con) throws SQLException {

		PreparedStatement ps = null;
		ResultSet rs = null;

		List<CalendarBean> list = new ArrayList<>();

		String sql = "SELECT schid, typename, description, status, createdat " + "FROM scheduletype "
				+ "ORDER BY schid DESC";

		try {

			log.info("CalendarDao : Getting schedule types");

			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();

			while (rs.next()) {

				CalendarBean bean = new CalendarBean();

				bean.setSchid(rs.getString("schid"));
				bean.setTypename(rs.getString("typename"));
				bean.setDescription(rs.getString("description"));
				bean.setStatus(rs.getString("status"));
				bean.setCreatedat(rs.getString("createdat"));

				list.add(bean);
			}

			log.info("CalendarDao : Schedule types retrieved. count={}", list.size());

		} finally {

			close(rs);
			close(ps);
		}

		return list;
	}

	/*
	 * ============================================================ 2. GET COMBINED
	 * SCHEDULE EVENT DETAILS
	 *
	 * schedule_events + scheduletype
	 * ============================================================
	 */
	/*
	 * public List<CalendarBean> getScheduleEventDetails(Connection con,
	 * CalendarBean bean) throws SQLException {
	 * 
	 * PreparedStatement ps = null; ResultSet rs = null;
	 * 
	 * List<CalendarBean> list = new ArrayList<>();
	 * 
	 * StringBuilder sql = new StringBuilder();
	 * 
	 * sql.append("SELECT " + "se.event_id, " + "se.schid, " + "st.typename, " +
	 * "se.title, " + "se.targetaudi, " + "se.startdate, " + "se.enddate, " +
	 * "se.starttime, " + "se.endtime, " + "se.description, " + "se.status, " +
	 * "se.createdat " + "FROM schedule_events se " + "LEFT JOIN scheduletype st " +
	 * "ON st.schid = se.schid ");
	 * 
	 * List<String> conditions = new ArrayList<>(); List<Object> parameters = new
	 * ArrayList<>();
	 * 
	 * if (bean != null) {
	 * 
	 * if (bean.getEventId() != null && !bean.getEventId().trim().isEmpty()) {
	 * 
	 * conditions.add("se.event_id = ?"); parameters.add(bean.getEventId()); }
	 * 
	 * if (bean.getSchid() != null && !bean.getSchid().trim().isEmpty()) {
	 * 
	 * conditions.add("se.schid = ?"); parameters.add(bean.getSchid()); }
	 * 
	 * if (bean.getStatus() != null && !bean.getStatus().trim().isEmpty()) {
	 * 
	 * conditions.add("se.status = ?"); parameters.add(bean.getStatus()); }
	 * 
	 * if (bean.getTargetaudi() != null && !bean.getTargetaudi().trim().isEmpty()) {
	 * 
	 * conditions.add("se.targetaudi = ?"); parameters.add(bean.getTargetaudi()); }
	 * }
	 * 
	 * if (!conditions.isEmpty()) {
	 * 
	 * sql.append(" WHERE "); sql.append(String.join(" AND ", conditions)); }
	 * 
	 * sql.append(" ORDER BY se.startdate ASC, se.starttime ASC");
	 * 
	 * try {
	 * 
	 * log.info("CalendarDao : Getting combined schedule details");
	 * 
	 * ps = con.prepareStatement(sql.toString());
	 * 
	 * for (int i = 0; i < parameters.size(); i++) {
	 * 
	 * ps.setObject(i + 1, parameters.get(i)); }
	 * 
	 * rs = ps.executeQuery();
	 * 
	 * while (rs.next()) {
	 * 
	 * CalendarBean result = new CalendarBean();
	 * 
	 * result.setEventId(rs.getString("event_id"));
	 * 
	 * result.setSchid(rs.getString("schid"));
	 * 
	 * result.setTypename(rs.getString("typename"));
	 * 
	 * result.setTitle(rs.getString("title"));
	 * 
	 * result.setTargetaudi(rs.getString("targetaudi"));
	 * 
	 * result.setStartdate(rs.getString("startdate"));
	 * 
	 * result.setEnddate(rs.getString("enddate"));
	 * 
	 * result.setStarttime(rs.getString("starttime"));
	 * 
	 * result.setEndtime(rs.getString("endtime"));
	 * 
	 * result.setDescription(rs.getString("description"));
	 * 
	 * result.setStatus(rs.getString("status"));
	 * 
	 * result.setCreatedat(rs.getString("createdat"));
	 * 
	 * list.add(result); }
	 * 
	 * log.info("CalendarDao : Combined schedule details retrieved. count={}",
	 * list.size());
	 * 
	 * } finally {
	 * 
	 * close(rs); close(ps); }
	 * 
	 * return list; }
	 */

	/*
	 * ============================================================ 3. GET SINGLE
	 * EVENT ============================================================
	 */
	/*
	 * public CalendarBean getScheduleEventById(Connection con, String eventId)
	 * throws SQLException {
	 * 
	 * PreparedStatement ps = null; ResultSet rs = null;
	 * 
	 * CalendarBean bean = null;
	 * 
	 * String sql = "SELECT " + "se.event_id, " + "se.schid, " + "st.typename, " +
	 * "se.title, " + "se.targetaudi, " + "se.startdate, " + "se.enddate, " +
	 * "se.starttime, " + "se.endtime, " + "se.description, " + "se.status, " +
	 * "se.createdat " + "FROM schedule_events se " + "LEFT JOIN scheduletype st " +
	 * "ON st.schid = se.schid " + "WHERE se.event_id = ?";
	 * 
	 * try {
	 * 
	 * ps = con.prepareStatement(sql);
	 * 
	 * ps.setString(1, eventId);
	 * 
	 * rs = ps.executeQuery();
	 * 
	 * if (rs.next()) {
	 * 
	 * bean = new CalendarBean();
	 * 
	 * bean.setEventId(rs.getString("event_id"));
	 * 
	 * bean.setSchid(rs.getString("schid"));
	 * 
	 * bean.setTypename(rs.getString("typename"));
	 * 
	 * bean.setTitle(rs.getString("title"));
	 * 
	 * bean.setTargetaudi(rs.getString("targetaudi"));
	 * 
	 * bean.setStartdate(rs.getString("startdate"));
	 * 
	 * bean.setEnddate(rs.getString("enddate"));
	 * 
	 * bean.setStarttime(rs.getString("starttime"));
	 * 
	 * bean.setEndtime(rs.getString("endtime"));
	 * 
	 * bean.setDescription(rs.getString("description"));
	 * 
	 * bean.setStatus(rs.getString("status"));
	 * 
	 * bean.setCreatedat(rs.getString("createdat")); }
	 * 
	 * } finally {
	 * 
	 * close(rs); close(ps); }
	 * 
	 * return bean; }
	 */

	/*
	 * ============================================================ 4. INSERT
	 * SCHEDULE TYPE ============================================================
	 */
	public CalendarBean insertScheduleType(Connection con, CalendarBean bean) throws SQLException {
		System.out.println("this is the username dao"+bean.getUsername());
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "INSERT INTO scheduletype " + "(typename, description, status, createdat,username) "
				+ "VALUES (?, ?, ?, NOW(),?)";
		try {
			log.info("CalendarDao : Schedule type insert started. typename={}", bean.getTypename());
			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bean.getTypename());
			ps.setString(2, bean.getDescription());
			ps.setString(3, bean.getStatus());
			ps.setString(4, bean.getUsername());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				rs = ps.getGeneratedKeys();
				if (rs.next()) {
					bean.setSchid(rs.getString(1));
					log.info("Schedule type inserted successfully. schid={}", bean.getSchid());
				}
				return bean;
			}
			return null;
		} finally {
			close(rs);
			close(ps);
		}
	}

	/*
	 * ============================================================ 5. INSERT
	 * SCHEDULE EVENT ============================================================
	 */
	public CalendarBean insertScheduleEvent(Connection con, CalendarBean bean) throws SQLException {

		PreparedStatement ps = null;
		ResultSet rs = null;

		String sql = "INSERT INTO schedule_events " + "(schid, title, targetaudi, startdate, enddate, "
				+ "starttime, endtime, description, status, createdat,username) " + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, NOW(),?)";

		try {

			log.info("CalendarDao : Schedule event insert started. title={}", bean.getTitle());

			ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, bean.getSchid());
			ps.setString(2, bean.getTitle());
			ps.setString(3, bean.getTargetaudi());
			ps.setString(4, bean.getStartdate());
			ps.setString(5, bean.getEnddate());
			ps.setString(6, bean.getStarttime());
			ps.setString(7, bean.getEndtime());
			ps.setString(8, bean.getDescription());
			ps.setString(9, bean.getStatus());
			ps.setString(10, bean.getUsername());

			int rows = ps.executeUpdate();

			if (rows > 0) {

				rs = ps.getGeneratedKeys();

				if (rs.next()) {

					bean.setEventId(rs.getString(1));

					log.info("Schedule event inserted successfully. eventId={}", bean.getEventId());
				}

				return bean;
			}

			return null;

		} finally {

			close(rs);
			close(ps);
		}
	}

	/*
	 * ============================================================ 6. UPDATE
	 * SCHEDULE TYPE ============================================================
	 */
	public boolean updateScheduleType(Connection con, CalendarBean bean) throws SQLException {

		PreparedStatement ps = null;

		String sql = "UPDATE scheduletype " + "SET typename = ?, " + "description = ?, " + "status = ? "
				+ "WHERE schid = ?";

		try {

			log.info("CalendarDao : Schedule type update started. schid={}", bean.getSchid());

			ps = con.prepareStatement(sql);

			ps.setString(1, bean.getTypename());

			ps.setString(2, bean.getDescription());

			ps.setString(3, bean.getStatus());

			ps.setString(4, bean.getSchid());

			int rows = ps.executeUpdate();

			log.info("Schedule type update completed. schid={}, rows={}", bean.getSchid(), rows);

			return rows > 0;

		} finally {

			close(ps);
		}
	}

	/*
	 * ============================================================ 7. UPDATE
	 * SCHEDULE EVENT ============================================================
	 */
	public boolean updateScheduleEvent(Connection con, CalendarBean bean) throws SQLException {

		PreparedStatement ps = null;

		String sql = "UPDATE schedule_events " + "SET schid = ?, " + "title = ?, " + "targetaudi = ?, "
				+ "startdate = ?, " + "enddate = ?, " + "starttime = ?, " + "endtime = ?, " + "description = ?, "
				+ "status = ? " + "WHERE event_id = ?";

		try {

			log.info("CalendarDao : Schedule event update started. eventId={}", bean.getEventId());

			ps = con.prepareStatement(sql);

			ps.setString(1, bean.getSchid());

			ps.setString(2, bean.getTitle());

			ps.setString(3, bean.getTargetaudi());

			ps.setString(4, bean.getStartdate());

			ps.setString(5, bean.getEnddate());

			ps.setString(6, bean.getStarttime());

			ps.setString(7, bean.getEndtime());

			ps.setString(8, bean.getDescription());

			ps.setString(9, bean.getStatus());

			ps.setString(10, bean.getEventId());

			int rows = ps.executeUpdate();

			log.info("Schedule event update completed. eventId={}, rows={}", bean.getEventId(), rows);

			return rows > 0;

		} finally {

			close(ps);
		}
	}

	/*
	 * ============================================================ 8. DELETE
	 * SCHEDULE EVENT ============================================================
	 */
	public boolean deleteScheduleEvent(Connection con, String eventId) throws SQLException {

		PreparedStatement ps = null;

		String sql = "DELETE FROM schedule_events " + "WHERE event_id = ?";

		try {

			log.info("CalendarDao : Schedule event delete started. eventId={}", eventId);

			ps = con.prepareStatement(sql);

			ps.setString(1, eventId);

			int rows = ps.executeUpdate();

			log.info("Schedule event delete completed. eventId={}, rows={}", eventId, rows);

			return rows > 0;

		} finally {

			close(ps);
		}
	}

	/*
	 * ============================================================ 9. DELETE
	 * SCHEDULE TYPE
	 *
	 * Because schedule_events has:
	 *
	 * FOREIGN KEY (schid) REFERENCES scheduletype(schid) ON DELETE CASCADE
	 *
	 * deleting the type will automatically delete its events.
	 * ============================================================
	 */
	public boolean deleteScheduleType(Connection con, String schid) throws SQLException {

		PreparedStatement ps = null;

		String sql = "DELETE FROM scheduletype " + "WHERE schid = ?";

		try {

			log.info("CalendarDao : Schedule type delete started. schid={}", schid);

			ps = con.prepareStatement(sql);

			ps.setString(1, schid);

			int rows = ps.executeUpdate();

			log.info("Schedule type delete completed. schid={}, rows={}", schid, rows);

			return rows > 0;

		} finally {

			close(ps);
		}
	}

	/*
	 * ============================================================ 10. CHECK
	 * SCHEDULE TYPE ============================================================
	 */
	public boolean checkScheduleType(
	        Connection con,
	        CalendarBean bean) throws SQLException {

	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    String sql =
	            "SELECT schid "
	            + "FROM scheduletype "
	            + "WHERE typename = ? "
	            + "LIMIT 1";

	    try {

	        ps = con.prepareStatement(sql);

	        ps.setString(
	                1,
	                bean.getTypename());

	        rs = ps.executeQuery();

	        return rs.next();

	    } finally {

	        close(rs);
	        close(ps);
	    }
	}



	/*
	 * ============================================================ 12. CHECK
	 * SCHEDULE EVENT FOR UPDATE
	 *
	 * Same validation as above but excludes current event.
	 * ============================================================
	 */
	
	public boolean checkScheduleEvent(
	        Connection con,
	        CalendarBean bean) throws SQLException {
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    String sql =
	            "SELECT event_id "
	            + "FROM schedule_events "
	            + "WHERE schid = ? "
	            + "AND title = ? "
	            + "AND startdate = ? "
	            + "LIMIT 1";
	    try {
	        ps = con.prepareStatement(sql);
	        ps.setInt(
	                1,
	                Integer.parseInt(bean.getSchid()));
	        ps.setString(
	                2,
	                bean.getTitle());
	        ps.setDate(
	                3,
	                java.sql.Date.valueOf(
	                        bean.getStartdate()));
	        rs = ps.executeQuery();
	        return rs.next();
	    } finally {
	        close(rs);
	        close(ps);
	    }
	}
	/*
	 * ============================================================ 13. GET ACTIVE
	 * EVENTS
	 *
	 * This method is specifically useful for FullCalendar.
	 *
	 * status = ACTIVE ============================================================
	 */
	public List<CalendarBean> getActiveScheduleEvents(Connection con) throws SQLException {

		PreparedStatement ps = null;
		ResultSet rs = null;

		List<CalendarBean> list = new ArrayList<>();

		String sql = "SELECT " + "se.event_id, " + "se.schid, " + "st.typename, " + "se.title, " + "se.targetaudi, "
				+ "se.startdate, " + "se.enddate, " + "se.starttime, " + "se.endtime, " + "se.description, "
				+ "se.status, " + "se.createdat " + "FROM schedule_events se " + "LEFT JOIN scheduletype st "
				+ "ON st.schid = se.schid " + "WHERE se.status = ? " + "ORDER BY se.startdate ASC, se.starttime ASC";

		try {

			ps = con.prepareStatement(sql);

			ps.setString(1, "ACTIVE");

			rs = ps.executeQuery();

			while (rs.next()) {

				CalendarBean bean = new CalendarBean();

				bean.setEventId(rs.getString("event_id"));

				bean.setSchid(rs.getString("schid"));

				bean.setTypename(rs.getString("typename"));

				bean.setTitle(rs.getString("title"));

				bean.setTargetaudi(rs.getString("targetaudi"));

				bean.setStartdate(rs.getString("startdate"));

				bean.setEnddate(rs.getString("enddate"));

				bean.setStarttime(rs.getString("starttime"));

				bean.setEndtime(rs.getString("endtime"));

				bean.setDescription(rs.getString("description"));

				bean.setStatus(rs.getString("status"));

				bean.setCreatedat(rs.getString("createdat"));

				list.add(bean);
			}

		} finally {

			close(rs);
			close(ps);
		}

		return list;
	}

	/*
	 * ============================================================ 14. GET EVENTS
	 * BY DATE RANGE
	 *
	 * Useful when FullCalendar requests only the visible range.
	 * ============================================================
	 */
	public List<CalendarBean> getScheduleEventsByDateRange(Connection con, String startDate, String endDate)
			throws SQLException {

		PreparedStatement ps = null;
		ResultSet rs = null;

		List<CalendarBean> list = new ArrayList<>();

		String sql = "SELECT " + "se.event_id, " + "se.schid, " + "st.typename, " + "se.title, " + "se.targetaudi, "
				+ "se.startdate, " + "se.enddate, " + "se.starttime, " + "se.endtime, " + "se.description, "
				+ "se.status, " + "se.createdat " + "FROM schedule_events se " + "LEFT JOIN scheduletype st "
				+ "ON st.schid = se.schid " + "WHERE se.status = ? " + "AND se.startdate <= ? " + "AND se.enddate >= ? "
				+ "ORDER BY se.startdate ASC, se.starttime ASC";

		try {

			ps = con.prepareStatement(sql);

			ps.setString(1, "ACTIVE");
			ps.setString(2, endDate);
			ps.setString(3, startDate);

			rs = ps.executeQuery();

			while (rs.next()) {

				CalendarBean bean = new CalendarBean();

				bean.setEventId(rs.getString("event_id"));

				bean.setSchid(rs.getString("schid"));

				bean.setTypename(rs.getString("typename"));

				bean.setTitle(rs.getString("title"));

				bean.setTargetaudi(rs.getString("targetaudi"));

				bean.setStartdate(rs.getString("startdate"));

				bean.setEnddate(rs.getString("enddate"));

				bean.setStarttime(rs.getString("starttime"));

				bean.setEndtime(rs.getString("endtime"));

				bean.setDescription(rs.getString("description"));

				bean.setStatus(rs.getString("status"));

				bean.setCreatedat(rs.getString("createdat"));

				list.add(bean);
			}

		} finally {

			close(rs);
			close(ps);
		}

		return list;
	}

	public List<CalendarBean> getScheduleEventDetails(Connection con, CalendarBean bean) throws SQLException {
		List<CalendarBean> list = new ArrayList<>();
		PreparedStatement ps = null;
		ResultSet rs = null;
		StringBuilder sql = new StringBuilder();
		sql.append("SELECT ");
		/*
		 * * -------------------------------------------------------- * schedule_events
		 * columns * --------------------------------------------------------
		 */ sql.append("se.event_id, ");
		sql.append("se.schid, ");
		sql.append("se.title,se.place, ");
		sql.append("se.targetaudi, ");
		sql.append("se.startdate, ");
		sql.append("se.enddate, ");
		sql.append("se.starttime, ");
		sql.append("se.endtime, ");
		sql.append("se.description AS eventdescription, ");
		sql.append("se.status AS eventstatus, ");
		sql.append("se.createdat AS eventcreatedat, ");
		/*
		 * * -------------------------------------------------------- * scheduletype
		 * columns * --------------------------------------------------------
		 */ sql.append("st.schid AS typeschid, ");
		sql.append("st.typename, ");
		sql.append("st.description AS typedescription, ");
		sql.append("st.status AS typestatus, ");
		sql.append("st.createdat AS typecreatedat ");
		/*
		 * * -------------------------------------------------------- * TABLE JOIN *
		 * --------------------------------------------------------
		 */ sql.append("FROM schedule_events se ");
		sql.append("LEFT JOIN scheduletype st " + "ON se.schid = st.schid ");
		/*
		 * * -------------------------------------------------------- * WHERE *
		 * --------------------------------------------------------
		 */ sql.append("WHERE 1 = 1 ");
		/*
		 * * -------------------------------------------------------- * DYNAMIC FILTERS
		 * * --------------------------------------------------------
		 */ if (bean != null && bean.getEventId() != null && !bean.getEventId().trim().isEmpty()) {
			sql.append("AND se.event_id = ? ");
		}
		if (bean != null && bean.getSchid() != null && !bean.getSchid().trim().isEmpty()) {
			sql.append("AND se.schid = ? ");
		}
		if (bean != null && bean.getStatus() != null && !bean.getStatus().trim().isEmpty()) {
			sql.append("AND se.status = ? ");
		}
		if (bean != null && bean.getTargetaudi() != null && !bean.getTargetaudi().trim().isEmpty()) {
			sql.append("AND se.targetaudi = ? ");
		}
		/*
		 * * -------------------------------------------------------- * ORDER *
		 * --------------------------------------------------------
		 */ sql.append("ORDER BY se.startdate ASC, " + "se.starttime ASC, " + "se.event_id ASC");
		try {
			ps = con.prepareStatement(sql.toString());
			int index = 1;
			/*
			 * * ---------------------------------------------------- * SET PARAMETERS *
			 * ----------------------------------------------------
			 */ if (bean != null && bean.getEventId() != null && !bean.getEventId().trim().isEmpty()) {
				ps.setInt(index++, Integer.parseInt(bean.getEventId()));
			}
			if (bean != null && bean.getSchid() != null && !bean.getSchid().trim().isEmpty()) {
				ps.setInt(index++, Integer.parseInt(bean.getSchid()));
			}
			if (bean != null && bean.getStatus() != null && !bean.getStatus().trim().isEmpty()) {
				ps.setString(index++, bean.getStatus());
			}
			if (bean != null && bean.getTargetaudi() != null && !bean.getTargetaudi().trim().isEmpty()) {
				ps.setString(index++, bean.getTargetaudi());
			}
			/*
			 * * ---------------------------------------------------- * EXECUTE *
			 * ----------------------------------------------------
			 */ rs = ps.executeQuery();
			/*
			 * * ---------------------------------------------------- * RESULT MAPPING *
			 * ----------------------------------------------------
			 */ while (rs.next()) {
				CalendarBean result = new CalendarBean();
				/* * schedule_events */ result.setEventId(rs.getString("event_id"));
				result.setSchid(rs.getString("schid"));
				result.setTitle(rs.getString("title"));
				result.setTargetaudi(rs.getString("targetaudi"));
				result.setStartdate(rs.getString("startdate"));
				result.setEnddate(rs.getString("enddate"));
				result.setStarttime(rs.getString("starttime"));
				result.setEndtime(rs.getString("endtime"));
				result.setDescription(rs.getString("eventdescription"));
				result.setStatus(rs.getString("eventstatus"));
				result.setPlace(rs.getString("se.place"));
				result.setCreatedat(rs.getString("eventcreatedat"));
				/* * scheduletype */ result.setTypename(rs.getString("typename"));
				result.setTypedescription(rs.getString("typedescription"));
				result.setTypestatus(rs.getString("typestatus"));
				result.setTypecreatedat(rs.getString("typecreatedat"));
				/* * Add to list */ list.add(result);
			}
			log.info("Calendar details fetched successfully. " + "Record count: {}", list.size());
		} catch (SQLException e) {
			log.error("Error fetching combined calendar details.", e);
			throw e;
		} finally {
			close(rs);
			close(ps);
		}
		return list;
	}

	/**
	 * * ============================================================ * GET SINGLE
	 * EVENT BY EVENT ID *
	 * ============================================================
	 */
	public CalendarBean getScheduleEventById(Connection con, String eventId) throws SQLException {
		CalendarBean bean = new CalendarBean();
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT " + "se.event_id, " + "se.schid, " + "se.title, " + "se.targetaudi, " + "se.startdate, "
				+ "se.enddate, " + "se.starttime, " + "se.endtime, " + "se.description AS eventdescription, "
				+ "se.status AS eventstatus, " + "se.createdat AS eventcreatedat, " + "st.schid AS typeschid, "
				+ "st.typename, " + "st.description AS typedescription, " + "st.status AS typestatus, "
				+ "st.createdat AS typecreatedat " + "FROM schedule_events se " + "LEFT JOIN scheduletype st "
				+ "ON se.schid = st.schid " + "WHERE se.event_id = ?";
		try {
			ps = con.prepareStatement(sql);
			ps.setInt(1, Integer.parseInt(eventId));
			rs = ps.executeQuery();
			if (rs.next()) {
				bean.setEventId(rs.getString("event_id"));
				bean.setSchid(rs.getString("schid"));
				bean.setTitle(rs.getString("title"));
				bean.setTargetaudi(rs.getString("targetaudi"));
				bean.setStartdate(rs.getString("startdate"));
				bean.setEnddate(rs.getString("enddate"));
				bean.setStarttime(rs.getString("starttime"));
				bean.setEndtime(rs.getString("endtime"));
				bean.setDescription(rs.getString("eventdescription"));
				bean.setStatus(rs.getString("eventstatus"));
				bean.setCreatedat(rs.getString("eventcreatedat"));
				bean.setTypename(rs.getString("typename"));
				bean.setTypedescription(rs.getString("typedescription"));
				bean.setTypestatus(rs.getString("typestatus"));
				bean.setTypecreatedat(rs.getString("typecreatedat"));
				return bean;
			}
		} finally {
			close(rs);
			close(ps);
		}
		return null;
	}
}