package com.supdevinci.rebelalliancemissionplanner.exception;

public class VehicleMissingException extends MissionException{

    public VehicleMissingException(String vehiculeName){
        super("The vehicle is missing : "+vehiculeName);
    }
}
