/**
 * Copyright 2015 Apple, Inc
 * Apple Internal Use Only
 **/


package dateandtime;


/**
 * General constants of use for the entire module
 */
public interface ServiceConstants {
    /**
     * Location of this module's properties on the classpath
     */
    String DEFAULT_SERVICE_PROPERTIES = "telemetry-service.properties";


    // Metrics
    String METRICS_LOGGER = "telemetry-service.metrics";
    String CASSANDRA_DATASOURCE_DEFAULT = "telemetrics";

    // Cassandra
    // TODO: Give the constants and values meaningful names
    String JAVA_SYSTEM_PROPERTY_TRUSTSTORE_LOCATION = "javax.net.ssl.trustStore";
    String JAVA_SYSTEM_PROPERTY_TRUSTSTORE_PASSWORD = "javax.net.ssl.trustStorePassword";
    String JAVA_SYSTEM_PROPERTY_KEYSTORE_LOCATION = "javax.net.ssl.keyStore";
    String JAVA_SYSTEM_PROPERTY_KEYSTORE_PASSWORD = "javax.net.ssl.keyStorePassword";
    String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    String DATE_TIME_FORMAT_MS = "yyyy-MM-dd HH:mm:ss.SSS";
    String DATE_TIME_HOUR_FORMAT = "yyyy-MM-dd HH:00:00";
    String DATE_TIME_HOUR_FORMAT_PARTITION = "yyyy-MM-dd-HH:00:00";
    String DATE_TIME_ONLY_HOUR_FORMAT = "yyyy-MM-dd HH";
    String DATE_TIME_MONTH_FORMAT = "yyyy-MM";
    String DATE_TIME_T_Z = "yyyy-MM-dd'T'HH:mm:ss'Z'";
    String DATE_TIME_T_Z_IN_HOUR = "yyyy-MM-dd'T'HH:00:00'Z'";
    String DATE_PARTITION_HOUR_FORMAT = "yyyy-MM-dd-HH";
    Integer DEFAULT_HOUR_INTERVAL = 1;

    String DATE_TIME_ZONE = "UTC";
    String DATE_TIME_DAY_FORMAT = "yyyy-MM-dd"; //weekly (yyyy-MM-ww) and daily (yyyy-MM-dd) and hourly (yyyy-MM-dd-HH)
    String PAGING_STATE_FINAL = "PAGINGEXHAUSTED";
    String DATE_TIME_HOUR_MINUTE_FORMAT = "yyyy-MM-dd HH:mm:00";
}
