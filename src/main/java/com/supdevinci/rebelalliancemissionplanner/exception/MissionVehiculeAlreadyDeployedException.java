package com.supdevinci.rebelalliancemissionplanner.exception;

public class MissionVehiculeAlreadyDeployedException extends MissionException{
    public MissionVehiculeAlreadyDeployedException(String vehiculeName) {
        super("The current vehicule "+vehiculeName+" is already deployed");
    }

    public MissionVehiculeAlreadyDeployedException(String vehiculeName, String planetName) {
        super("The current vehicule "+vehiculeName+" is already deployed in the planet "+planetName);
    }
}
