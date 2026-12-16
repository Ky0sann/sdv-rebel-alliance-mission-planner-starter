package com.supdevinci.rebelalliancemissionplanner.exception;

public class MissionMissingException extends MissionException{

    public MissionMissingException(String missionName){
        super("La mission suivante est introuvable : "+missionName);
    }
}
