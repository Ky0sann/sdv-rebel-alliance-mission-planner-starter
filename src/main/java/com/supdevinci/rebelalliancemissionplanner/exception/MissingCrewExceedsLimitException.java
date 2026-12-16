package com.supdevinci.rebelalliancemissionplanner.exception;

public class MissingCrewExceedsLimitException extends Exception {
    public MissingCrewExceedsLimitException(Integer currentMembers, Integer maxMembers ) {
        super("the crew number ("+currentMembers+") exceeded the vehicle's limit("+maxMembers+")");
    }
}
