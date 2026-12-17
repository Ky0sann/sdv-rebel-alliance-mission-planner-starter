package com.supdevinci.rebelalliancemissionplanner.exception;

public class MissionCrewMissingRequiredCharacterException extends MissionException {
    public MissionCrewMissingRequiredCharacterException(String nomVaisseau) {
        super("Le vaisseau "+nomVaisseau+" doit être piloté par des personnes précises. Ajoutez un des pilotes requis");
    }
}
