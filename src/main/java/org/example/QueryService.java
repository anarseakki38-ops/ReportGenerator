package org.example;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
public class QueryService {

    private final JdbcTemplate jdbcTemplate;

    public QueryService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * Execute SQL with optional date parameters.
     *
     * @param sql      SQL containing optional :FromDate and :ToDate
     * @param fromDate String in 'DD-MM-YYYY' format (can be null)
     * @param toDate   String in 'DD-MM-YYYY' format (can be null)
     * @return List of rows as Map<String,Object>
     */
    public List<Map<String, Object>> runQuery(String sql, String fromDate, String toDate) {
        sql = cleanSql(sql);

        // Replace date placeholders if provided
        if (fromDate != null && toDate != null) {
            fromDate = validateDate(fromDate);
            toDate = validateDate(toDate);
            sql = sql.replaceAll(":FromDate", "TO_DATE('" + fromDate + "', 'DD-MM-YYYY')");
            sql = sql.replaceAll(":ToDate", "TO_DATE('" + toDate + "', 'DD-MM-YYYY')");
        }

        try {
            System.out.println("Executing query...");
            return jdbcTemplate.queryForList(sql);
        } catch (Exception e) {
            // Log error but return empty list to continue batch processing
            System.out.println("Error executing query: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    /**
     * Overload to allow old-style call without dates
     */
    public List<Map<String, Object>> runQuery(String sql) {
        return runQuery(sql, null, null);
    }

    /**
     * Cleans and prepares SQL before execution
     */
    private String cleanSql(String sql) {
        sql = sql.trim();
        if (sql.endsWith(";")) {
            sql = sql.substring(0, sql.length() - 1);
        }

        sql = sql.replace("\r", " ").replace("\n", " ").trim();

        if (sql.matches("(?i).*(DROP |ALTER |TRUNCATE ).*")) {
            throw new RuntimeException("Dangerous SQL detected. DDL is not allowed.");
        }

        return sql;
    }

    /**
     * Validate date string format DD-MM-YYYY
     */
    private String validateDate(String date) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        sdf.setLenient(false);
        try {
            sdf.parse(date.trim());
            return date.trim();
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date format: " + date + ". Expected DD-MM-YYYY.");
        }
    }
}