package com.supdevinci.rebelalliancemissionplanner.exception;

public class VehicleMissingException extends  Exception{

    public VehicleMissingException(String vehiculeName){
        super("Le vehicule suivant est introuvable : "+vehiculeName);
    }
}
