package com.supdevinci.rebelalliancemissionplanner.api;

import com.supdevinci.rebelalliancemissionplanner.exception.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MissionExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(MissionExceptionHandler.class);
    private final Level exceptionLogLevel;

    public MissionExceptionHandler(@Value("${mission.exception-log-level:WARN}") Level exceptionLogLevel) {
        this.exceptionLogLevel = exceptionLogLevel;
    }
    @ExceptionHandler({
            MissionMissingException.class,
            PlanetMissingException.class,
            VehicleMissingException.class,
            PersonMissingException.class
    })
    public ProblemDetail handleMissingResource(MissionException exception) {
        return logProblem(HttpStatus.NOT_FOUND, exception);
    }

    @ExceptionHandler({MissionVehiculeAlreadyDeployedException.class,
                     MissionLimitReachedException.class,
                     MissionAlreadyCompletedException.class})
    public ProblemDetail handleConflicts(MissionException exception) {
        return logProblem(HttpStatus.CONFLICT, exception);
    }

    @ExceptionHandler(MissionCrewMissingRequiredCharacterException.class)
    public ProblemDetail handleMissingRequiredCharacter(MissionCrewMissingRequiredCharacterException exception) {
        return logProblem(HttpStatus.BAD_REQUEST, exception);
    }

    @ExceptionHandler(MissionCrewExceedsLimitException.class)
    public ProblemDetail handleCrewExceedsLimit(
            MissionCrewExceedsLimitException exception) {
        return logProblem(HttpStatus.valueOf(422), exception);
    }

    @ExceptionHandler(MissionException.class)
    public ProblemDetail handleInvalidMission(MissionException exception) {
        return logProblem(HttpStatus.BAD_REQUEST, exception);
    }

    @ExceptionHandler({
        SwapiUnavailableException.class,
        SwapiTimeoutException.class
    })
    public ProblemDetail handleSwapiUnavailable(MissionException exception) {
        return logProblem(HttpStatus.SERVICE_UNAVAILABLE, exception);
    }

    private ProblemDetail logProblem(HttpStatus status, MissionException exception) {
        log.atLevel(exceptionLogLevel).log("HTTP {}: {} - {}",
                status.value(),
                exception.getClass().getSimpleName(),
                exception.getMessage());
        return ProblemDetail.forStatusAndDetail(status, exception.getMessage());
    }
}
