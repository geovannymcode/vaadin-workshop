package com.geovannycode.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Character(
    int id,
    String name,
    String ki,
    String maxKi,
    String race,
    String gender,
    String description,
    String image,
    String affiliation
) {}
