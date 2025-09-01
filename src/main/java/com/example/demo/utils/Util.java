package com.example.demo.utils;

import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Util {
	private static final SimpleDateFormat FORMATTER = new SimpleDateFormat("yyyy/MM/dd");


    public static java.sql.Date stringToDate(String fechaString) {
        if (fechaString == null || fechaString.trim().isEmpty()) {
            return null;
        }
        try {
            Date utilDate = FORMATTER.parse(fechaString);
            return new java.sql.Date(utilDate.getTime());
        } catch (ParseException e) {
            throw new IllegalArgumentException("Formato de fecha inválido: " + fechaString +
                ". Formato esperado: yyyy/MM/dd", e);
        }
    }

    public static String sqlDateToString(java.sql.Date sqlDate) {
        if (sqlDate == null) {
            return null;
        }
        return FORMATTER.format(sqlDate);
    }

    public static String dateToString(Date utilDate) {
        if (utilDate == null) {
            return null;
        }
        return FORMATTER.format(utilDate);
    }

}
