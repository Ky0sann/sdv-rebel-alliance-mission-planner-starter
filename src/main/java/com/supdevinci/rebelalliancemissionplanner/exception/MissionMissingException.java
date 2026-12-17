package com.supdevinci.rebelalliancemissionplanner.exception;

public class MissionMissingException extends MissionException{

    public MissionMissingException(String missionName){
        super("Mission not found : "+missionName);
    }

    public MissionMissingException(){
        super("Mission not found");
    }
}
