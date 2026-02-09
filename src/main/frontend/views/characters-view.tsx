import { useEffect, useState } from "react";
import { DragonBallEndpoint } from "Frontend/generated/endpoints";
import { VerticalLayout } from "@vaadin/react-components/VerticalLayout";
import { HorizontalLayout } from "@vaadin/react-components/HorizontalLayout";
import { TextField } from "@vaadin/react-components/TextField";
import { ProgressBar } from "@vaadin/react-components/ProgressBar";
import { Button } from "@vaadin/react-components/Button";
import CharacterCard from "../components/CharacterCard";
import CharacterDetail from "../components/CharacterDetail";
import CharacterDTO from "Frontend/generated/com/geovannycode/dto/CharacterDTO";
import "./characters-view.css";

export default function CharactersView() {
  const [characters, setCharacters] = useState<CharacterDTO[]>([]);
  const [loading, setLoading] = useState(true);
  const [filteredCharacters, setFilteredCharacters] = useState<CharacterDTO[]>(
    [],
  );
  const [selectedCharacter, setSelectedCharacter] =
    useState<CharacterDTO | null>(null);
  const [searchQuery, setSearchQuery] = useState("");

  useEffect(() => {
    loadCharacters();
  }, []);

  const loadCharacters = async () => {
    setLoading(true);
    try {
      const result = await DragonBallEndpoint.getCharacters(1, 20);
      const filteredResult = (result ?? []).filter(
        (char): char is CharacterDTO => char !== undefined,
      );
      setCharacters(filteredResult);
      setFilteredCharacters(filteredResult);
    } catch (error) {
      console.error("Error loading characters:", error);
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return (
      <VerticalLayout
        theme="padding spacing"
        style={{ alignItems: "center", padding: "2rem" }}
      >
        <h2>🐉 Invocando Guerreros...</h2>
        <ProgressBar indeterminate style={{ width: "300px" }} />
      </VerticalLayout>
    );
  }

  const handleCharacterClick = (character: CharacterDTO) => {
    setSelectedCharacter(character);
  };

  const handleCloseDetail = () => {
    setSelectedCharacter(null);
  };

  return (
    <VerticalLayout theme="padding spacing" className="characters-view">
      {/* Header */}
      <div className="header">
        <h1>🐉 Explorador de Personajes Dragon Ball</h1>
        <p className="subtitle">
          Descubre los guerreros más poderosos del universo Dragon Ball
        </p>
      </div>

      {/* Search Bar */}
      <HorizontalLayout
        theme="spacing"
        style={{ width: "100%", maxWidth: "600px" }}
      >
        <TextField
          placeholder="Buscar por nombre o raza..."
          value={searchQuery}
          onValueChanged={(e) => setSearchQuery(e.detail.value)}
          style={{ flex: 1 }}
          clearButtonVisible
        />
        <Button theme="primary" onClick={loadCharacters}>
          🔄 Actualizar
        </Button>
      </HorizontalLayout>

      {/* Results Count */}
      <div className="results-count">
        {filteredCharacters.length === 0 ? (
          <span>😢 No se encontraron guerreros</span>
        ) : (
          <span>⚡ {filteredCharacters.length} guerrero(s) encontrado(s)</span>
        )}
      </div>

      {/* Character Grid */}
      <div className="characters-grid">
        {filteredCharacters.map((character) => (
          <CharacterCard
            key={character.id}
            character={character}
            onClick={() => handleCharacterClick(character)}
          />
        ))}
      </div>

      {/* Character Detail Modal */}
      {selectedCharacter && (
        <CharacterDetail
          character={selectedCharacter}
          onClose={handleCloseDetail}
        />
      )}
    </VerticalLayout>
  );
}
