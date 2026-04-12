package edu.eci.dosw.library.core.util;

import java.util.Calendar;
import java.util.Date;

public class DateUtil {

    private DateUtil() {}

    public static Date now() {
        return new Date();
    }

    public static Date addDays(Date date, int days) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DAY_OF_MONTH, days);
        return cal.getTime();
    }

    public static boolean isOverdue(Date returnDate) {
        return returnDate != null && returnDate.before(now());
    }

    public static long getOverdueDays(Date returnDate) {
        if (!isOverdue(returnDate)) return 0;
        return (now().getTime() - returnDate.getTime()) / (1000 * 60 * 60 * 24);
    }
}
