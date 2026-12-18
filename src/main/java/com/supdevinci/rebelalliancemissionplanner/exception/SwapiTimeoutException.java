package com.supdevinci.rebelalliancemissionplanner.exception;

public class SwapiTimeoutException extends MissionException {
     public SwapiTimeoutException() {
        super("The SWAPI reached its timeout limit. Please try again later.");
    }

     public SwapiTimeoutException(Throwable cause) {
        super("The SWAPI reached its timeout limit. Please try again later.", cause);
     }
}
