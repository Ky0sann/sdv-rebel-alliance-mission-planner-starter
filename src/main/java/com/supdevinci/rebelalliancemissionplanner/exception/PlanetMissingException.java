package com.supdevinci.rebelalliancemissionplanner.exception;

public class PlanetMissingException extends MissionException{

    public PlanetMissingException(String planetName){
        super("The planet is missing : "+planetName);
    }
}
