package com.myfiles.ms.common.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class contains utility methods for date functionality.
 * Every request is grouped by CorrelationID used to identify request flow in distributed service calls.
 * This class holds correlationId during request lifecycle for it to be available as part of API communication flow synchronous or asynchronous.
 * 
 * @author ROHAN
 */

public class DateUtil {

    private static final Logger log = LoggerFactory.getLogger(DateUtil.class);

    private static final String PACIFIC_TIME_ZONE_ID = "America/Los_Angeles";
    private static final String DATABASE_DATE_FORMAT = "yyyy-MM-dd HH:mm";
    private static final String PLAYWERK_DATE_FORMAT = "yyyy-MM-dd";
    private static final String HOURS_24_TIME_FORMAT = "HH:mm";
    private static final String HOURS_12_TIME_FORMAT = "hh:mm a";
    private static final String DATE_FORMAT_D_M_YYYY = "d/M/yyyy";
    private static final String DATE_FORMAT_M_D_YYYY = "M/d/yyyy";
    private static final String DATE_FORMAT_MM_DD_YYYY = "MM/dd/yyyy";
    public static final String TIME_ZONE_GMT = "GMT";

    private DateUtil() {
        // Private constructor to prevent instantiation
    }

    public static long getUTCTimeInMillis() {
        log.debug("ENTER DateUtil.getUTCTimeInMillis()");
        Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        long timeInMillis = cal.getTimeInMillis();
        log.debug("EXIT DateUtil.getUTCTimeInMillis()");
        return timeInMillis;
    }

    public static Date convertStringToDate(String dateString, String dateFormat) {
        log.debug("ENTER DateUtil.convertStringToDate()");
        SimpleDateFormat df = new SimpleDateFormat(dateFormat);
        Date date = null;
        try {
            date = df.parse(dateString);
        } catch (ParseException e) {
            log.error("Error parsing date string: {}", dateString, e);
        }
        log.debug("EXIT DateUtil.convertStringToDate()");
        return date;
    }

    public static String formatDate(String inDate, String inDateFormat, String outDateFormat) {
        log.debug("ENTER DateUtil.formatDate()");
        if (inDate == null) return null;

        try {
            SimpleDateFormat inFormat = new SimpleDateFormat(inDateFormat);
            SimpleDateFormat outFormat = new SimpleDateFormat(outDateFormat);
            Date date = inFormat.parse(inDate);
            String outDate = outFormat.format(date);
            log.debug("EXIT DateUtil.formatDate()");
            return outDate;
        } catch (ParseException e) {
            log.error("Error formatting date: {}", inDate, e);
            return null;
        }
    }

    public static String getPDTFormattedCurrentDate(String format) {
        log.debug("ENTER DateUtil.getPDTFormattedCurrentDate()");
        SimpleDateFormat formatter = new SimpleDateFormat(format);
        formatter.setTimeZone(TimeZone.getTimeZone(PACIFIC_TIME_ZONE_ID));
        String currentDate = formatter.format(new Date());
        log.debug("EXIT DateUtil.getPDTFormattedCurrentDate(): {}", currentDate);
        return currentDate;
    }

    public static OffsetDateTime getUTCOOffsetDateTime() {
        return OffsetDateTime.now(Clock.systemUTC());
    }

    public static ZonedDateTime getUTCZonedDateTime() {
        return ZonedDateTime.now(Clock.systemUTC());
    }

    public static LocalDate getCurrentPDTLocalDate() {
        return LocalDate.now(ZoneId.of(PACIFIC_TIME_ZONE_ID));
    }

    public static LocalDateTime getCurrentPDTLocalDateTime() {
        return LocalDateTime.now(ZoneId.of(PACIFIC_TIME_ZONE_ID));
    }

    public static LocalTime getCurrentPDTLocalTime() {
        return LocalTime.now(ZoneId.of(PACIFIC_TIME_ZONE_ID));
    }

    public static Date convertLocalDateTimeToDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.of(PACIFIC_TIME_ZONE_ID)).toInstant());
    }

    public static Date convertLocalDateToDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay(ZoneId.of(PACIFIC_TIME_ZONE_ID)).toInstant());
    }

    public static String convertToPDT(String dateString, String sourceFormat, String targetFormat) {
        log.debug("ENTER DateUtil.convertToPDT()");
        try {
            SimpleDateFormat sourceFormatter = new SimpleDateFormat(sourceFormat);
            Date parsedDate = sourceFormatter.parse(dateString);

            SimpleDateFormat targetFormatter = new SimpleDateFormat(targetFormat);
            targetFormatter.setTimeZone(TimeZone.getTimeZone(PACIFIC_TIME_ZONE_ID));
            String convertedDate = targetFormatter.format(parsedDate);

            log.debug("EXIT DateUtil.convertToPDT(): {}", convertedDate);
            return convertedDate;
        } catch (ParseException e) {
            log.error("Error converting date to PDT: {}", dateString, e);
            return null;
        }
    }
}
