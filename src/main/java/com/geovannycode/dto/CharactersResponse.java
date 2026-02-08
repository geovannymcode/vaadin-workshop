package com.geovannycode.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CharactersResponse(List<Character> items, Meta meta, Links links) {}
