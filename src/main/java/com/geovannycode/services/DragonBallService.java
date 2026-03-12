package com.geovannycode.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.geovannycode.dto.CharacterDTO;
import com.geovannycode.dto.CharactersPageDTO;
import com.geovannycode.dto.CharactersResponse;
import com.geovannycode.dto.DashboardStats;
import com.geovannycode.dto.Character;

@Service
public class DragonBallService {

    private final WebClient webClient;

   public DragonBallService(@Value("${dragonball.api.url}") String apiUrl) {
        this.webClient = WebClient.builder()
            .baseUrl(apiUrl)
            .build();
    }

    /**
     * Obtiene la lista de personajes
     */
    public List<Character> getCharacters(int page, int limit) {
        CharactersResponse response = webClient.get()
            .uri(uriBuilder -> uriBuilder
                .path("/characters")
                .queryParam("page", page)
                .queryParam("limit", limit)
                .build())
            .retrieve()
            .bodyToMono(CharactersResponse.class)
            .block();

        return response != null ? response.items() : List.of();
    }

    /**
     * Obtiene la respuesta paginada completa con meta y links
     */
    public CharactersPageDTO getCharactersPaged(int page, int limit) {
        CharactersResponse response = webClient.get()
            .uri(uriBuilder -> uriBuilder
                .path("/characters")
                .queryParam("page", page)
                .queryParam("limit", limit)
                .build())
            .retrieve()
            .bodyToMono(CharactersResponse.class)
            .block();

        if (response == null) {
            return new CharactersPageDTO(List.of(), null, null);
        }

        List<CharacterDTO> items = response.items().stream()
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

        return new CharactersPageDTO(items, response.meta(), response.links());
    }

    /**
     * Obtiene estadísticas generales
     */
    public DashboardStats getDashboardStats() {
        List<Character> characters = getCharacters(1, 10);

        int totalCharacters = characters.size();
        long saiyans = characters.stream()
            .filter(c -> c.race() != null && c.race().toLowerCase().contains("saiyan"))
            .count();
        long earthlings = characters.stream()
            .filter(c -> c.race() != null && c.race().toLowerCase().contains("human"))
            .count();

        double avgPower = characters.stream()
            .filter(c -> c.ki() != null && !c.ki().isEmpty())
            .mapToLong(c -> {
                try {
                    return Long.parseLong(c.ki().replaceAll("[^0-9]", ""));
                } catch (NumberFormatException e) {
                    return 0;
                }
            })
            .average()
            .orElse(0);

        return new DashboardStats(totalCharacters, (int) saiyans,
                                 (int) earthlings, avgPower);
    }

    
}
