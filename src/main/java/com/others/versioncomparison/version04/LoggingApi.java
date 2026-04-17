package com.others.versioncomparison.version04;

import java.util.logging.Level;
import java.util.logging.Logger;

public class LoggingApi {

    private final static Logger logger = Logger.getLogger(LoggingApi.class.getName());

    public static void main(String[] args) {

        logger.setLevel(Level.ALL);

        logger.setLevel(Level.OFF);

        logger.setLevel(Level.SEVERE);
        logger.setLevel(Level.WARNING);
        logger.setLevel(Level.INFO);
        logger.setLevel(Level.CONFIG);
        logger.setLevel(Level.FINE);
        logger.setLevel(Level.FINER);
        logger.setLevel(Level.FINEST);

        // set the LogLevel to Severe, only severe Messages will be written
        logger.setLevel(Level.SEVERE);
        logger.severe("Severe Log1");
        logger.warning("Warning Log1");
        logger.info("Info Log1");
        logger.finest("Finest Log1");

        // set the LogLevel to Info, severe, warning and info will be written
        // finest is still not written
        logger.setLevel(Level.INFO);
        logger.severe("Severe Log2");
        logger.warning("Warning Log2");
        logger.info("Info Log2");
        logger.finest("Finest Log2");
    }

}
