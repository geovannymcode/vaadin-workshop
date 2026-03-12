package com.geovannycode.dto;

import java.util.List;

public record CharactersPageDTO(
    List<CharacterDTO> items,
    Meta meta,
    Links links
) {}
