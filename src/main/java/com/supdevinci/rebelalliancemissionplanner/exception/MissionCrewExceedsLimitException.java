package com.supdevinci.rebelalliancemissionplanner.exception;

public class MissionCrewExceedsLimitException extends MissionException {
    public MissionCrewExceedsLimitException(int currentMembers, int maxMembers ) {
        super("the crew number ("+currentMembers+") exceeded the vehicle's limit("+maxMembers+")");
    }
}
