package com.supdevinci.rebelalliancemissionplanner.exception;

public class MissionAlreadyCompletedException extends MissionException {
    public MissionAlreadyCompletedException() {
        super("The mission has already been completed");
    }
}
