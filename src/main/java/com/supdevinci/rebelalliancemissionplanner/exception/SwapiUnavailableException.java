package com.supdevinci.rebelalliancemissionplanner.exception;

public class SwapiUnavailableException extends MissionException {
     public SwapiUnavailableException() {
        super("The SWAPI service is currently unavailable. Please try again later.");
    }

     public SwapiUnavailableException(Throwable cause) {
        super("The SWAPI service is currently unavailable. Please try again later.", cause);
     }
}
