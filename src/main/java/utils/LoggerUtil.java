package utils;

import org.apache.log4j.Logger;

public class LoggerUtil {
    static Logger log = Logger.getLogger(LoggerUtil.class);

    public static void info(String message) {
        log.info(message);
    }

    public static void error(String message) {
        log.error(message);
    }
}