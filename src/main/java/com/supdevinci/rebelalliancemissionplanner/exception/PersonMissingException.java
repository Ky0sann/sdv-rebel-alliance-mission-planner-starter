package com.supdevinci.rebelalliancemissionplanner.exception;

import java.awt.*;
import java.util.List;

public class PersonMissingException extends MissionException{

    public PersonMissingException(String personName){
        super("Le personnage suivant est introuvable : "+personName);
    }

    public PersonMissingException(List<String> missingPersonList){
        super("Le personnage suivant est introuvable : "+missingPersonList);
    }
}
