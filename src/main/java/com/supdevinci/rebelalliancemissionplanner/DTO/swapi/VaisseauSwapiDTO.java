package com.supdevinci.rebelalliancemissionplanner.DTO.swapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record VaisseauSwapiDTO(
        String name,
        String passengers,
        String url,
        List<String> pilots
) {}