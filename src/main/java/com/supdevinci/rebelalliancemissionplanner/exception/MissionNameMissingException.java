package com.supdevinci.rebelalliancemissionplanner.exception;

public class MissionNameMissingException extends MissionException {
    public MissionNameMissingException() {
        super("The mission name is missing");
    }
}
