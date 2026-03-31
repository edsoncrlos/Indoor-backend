package lsdi.IndoorBackend.common;

public class ApiPaths {
    /**
     * Endpoint used in the OFFLINE phase.
     * Handles operations related to data used for training algorithms.
     */
    public static final String OFFLINE  = "/training-data";
    /**
     * Endpoint used in the ONLINE phase.
     * Handles incoming requests and returns predictions.
     */
    public static final String ONLINE = "/inference";

    public static final String USER_LAST = "/users/{userId}/last";

    public static final String ORGANIZATION = "/organization";
    public static final String ORGANIZATION_ID = "/{organizationId}";
    public static final String USER = "/user";
    }
