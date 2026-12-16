package com.supdevinci.rebelalliancemissionplanner.exception;

public class MissionCrewEmptyException extends MissionException {
    public MissionCrewEmptyException() {
        super("The mission crew is empty");
    }
}
