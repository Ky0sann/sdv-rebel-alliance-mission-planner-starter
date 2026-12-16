package com.supdevinci.rebelalliancemissionplanner.exception;

import java.awt.*;
import java.util.List;

public class PersonMissingException extends MissionException{

    public PersonMissingException(String personName){
        super("The person is missing : "+personName);
    }

    public PersonMissingException(List<String> missingPersonList){
        super("The person is missing : "+missingPersonList);
    }
}
