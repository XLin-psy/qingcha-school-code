package com.sjsq.util;

import java.io.ObjectInputStream.GetField;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TimeUtil {
    public static Long getTime() {
        long time = System.currentTimeMillis();
        return time;
    }

    public static String getDateByTime(Long time) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String string = format.format(new Date(time));
        return string;
    }

}
