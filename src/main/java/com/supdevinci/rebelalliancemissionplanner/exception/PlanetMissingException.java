package com.supdevinci.rebelalliancemissionplanner.exception;

public class PlanetMissingException extends MissionException{

    public PlanetMissingException(String planetName){
        super("La planet suivante est introuvable : "+planetName);
    }
}
