package com.geovannycode.dto;

public record CharacterDTO(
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