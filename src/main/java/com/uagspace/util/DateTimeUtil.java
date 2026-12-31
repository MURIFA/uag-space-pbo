/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uagspace.util;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;

/**
 *
 * @author USER
 */
public final class DateTimeUtil {
     private static final DateTimeFormatter FMT_DATE =
            DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.forLanguageTag("id-ID"));
    private static final DateTimeFormatter FMT_TIME = DateTimeFormatter.ofPattern("HH:mm");
    private DateTimeUtil() {}
    public static LocalDate toLocalDate(Date utilDate) {
        if (utilDate == null) return null;
        return utilDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }
    public static String formatDate(LocalDate date) {
        return (date == null) ? "-" : date.format(FMT_DATE);
    }
    public static String formatTime(LocalTime time) {
        return (time == null) ? "-" : time.format(FMT_TIME);
    }
}
