package com.btp.fep.dummy.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DateUtil {
    private DateUtil() {

    }
    private final static String LV_yyyyMMddHHmmssSSS = "yyMMddHHmmssSSS";
    private final static String LV_yyyyMMddHHmmss = "yyyyMMddHHmmss";
    private final static String LV_yyyyMMddHHmm = "yyyyMMddHHmm";
    private final static String LV_yyyyMMdd = "yyyyMMdd";


    public static long getNow() {
        return new Date().getTime();
    }

    public static String getNowDayString() {
        SimpleDateFormat simpledateformat = new SimpleDateFormat(LV_yyyyMMdd, Locale.KOREA);
        return simpledateformat.format(new Date());
    }

    public static String getNowDayHourString() {
        SimpleDateFormat simpledateformat = new SimpleDateFormat(LV_yyyyMMddHHmmss, Locale.KOREA);
        return simpledateformat.format(new Date());
    }

    public static String getNowString() {
        SimpleDateFormat simpledateformat = new SimpleDateFormat(LV_yyyyMMddHHmmss, Locale.KOREA);
        return simpledateformat.format(new Date());
    }

    public static String getDetailNowString() {
        SimpleDateFormat simpledateformat = new SimpleDateFormat(LV_yyyyMMddHHmmssSSS, Locale.KOREA);
        return simpledateformat.format(new Date());
    }
    public static String getShortDateString() {
        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd", Locale.KOREA);
        return simpledateformat.format(new Date());
    }
    public static String getShortTimeString() {
        SimpleDateFormat simpledateformat = new SimpleDateFormat("HHmmss", Locale.KOREA);
        return simpledateformat.format(new Date());
    }


    public static String getNowTimeString() {
        return getNowString().substring(8, 14);
    }

    public static void main(String[] args) {
        String time = getDetailNowString();
        long nanoTime = System.nanoTime() % 1000000000L; // 1초 내의 나노초
        String nanoString = String.format("%05d", nanoTime);
        System.out.println(getDetailNowString());
        System.out.println(nanoTime);
        System.out.println(nanoString);
    }
}
