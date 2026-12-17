package com.supdevinci.rebelalliancemissionplanner.exception;

public class MissionLimitReachedException extends MissionException {
    public MissionLimitReachedException(int limite) {
        super("The mission limit has been reached : "+limite);
    }
}
