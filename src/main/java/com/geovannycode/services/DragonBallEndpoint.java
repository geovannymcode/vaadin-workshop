package com.geovannycode.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.geovannycode.dto.CharacterDTO;
import com.geovannycode.dto.CharactersPageDTO;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import com.vaadin.hilla.Endpoint;
@Endpoint
@AnonymousAllowed
public class DragonBallEndpoint {
    
    private final DragonBallService dragonBallService;

    public DragonBallEndpoint(@Autowired DragonBallService dragonBallService) {
        this.dragonBallService = dragonBallService;
    }

    /**
     * Obtiene lista de personajes
     */


    public List<CharacterDTO> getCharacters(int page, int limit) {
        return dragonBallService.getCharacters(page, limit).stream()
            .map(c -> new CharacterDTO(
                c.id(),
                c.name(),
                c.ki(),
                c.maxKi(),
                c.race(),
                c.gender(),
                c.description(),
                c.image(),
                c.affiliation()
            ))
            .toList();
    }

    /**
     * Obtiene la respuesta paginada completa con meta y links
     */
    public CharactersPageDTO getCharactersPaged(int page, int limit) {
        return dragonBallService.getCharactersPaged(page, limit);
    }
}
