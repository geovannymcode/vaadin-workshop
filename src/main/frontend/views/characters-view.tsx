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

const PAGE_LIMIT = 5;

export default function CharactersView() {
  const [characters, setCharacters] = useState<CharacterDTO[]>([]);
  const [loading, setLoading] = useState(true);
  const [selectedCharacter, setSelectedCharacter] =
    useState<CharacterDTO | null>(null);
  const [searchQuery, setSearchQuery] = useState("");

  const [currentPage, setCurrentPage] = useState(1);
  const [totalPages, setTotalPages] = useState(1);
  const [totalItems, setTotalItems] = useState(0);
  const [hasFirst, setHasFirst] = useState(false);
  const [hasPrevious, setHasPrevious] = useState(false);
  const [hasNext, setHasNext] = useState(false);
  const [hasLast, setHasLast] = useState(false);

  useEffect(() => {
    loadCharacters(1);
  }, []);

  const loadCharacters = async (page: number) => {
    setLoading(true);
    try {
      const result = await DragonBallEndpoint.getCharactersPaged(
        page,
        PAGE_LIMIT,
      );
      if (result) {
        const items = (result.items ?? []).filter(
          (char): char is CharacterDTO => char !== undefined,
        );
        setCharacters(items);

        if (result.meta) {
          setCurrentPage(result.meta.currentPage ?? 1);
          setTotalPages(result.meta.totalPages ?? 1);
          setTotalItems(result.meta.totalItems ?? 0);
        }

        if (result.links) {
          setHasFirst(!!result.links.first);
          setHasPrevious(!!result.links.previous);
          setHasNext(!!result.links.next);
          setHasLast(!!result.links.last);
        }
      }
    } catch (error) {
      console.error("Error loading characters:", error);
    } finally {
      setLoading(false);
    }
  };

  const goToFirst = () => loadCharacters(1);
  const goToPrevious = () => loadCharacters(Math.max(1, currentPage - 1));
  const goToNext = () => loadCharacters(Math.min(totalPages, currentPage + 1));
  const goToLast = () => loadCharacters(totalPages);

  const filteredCharacters = searchQuery
    ? characters.filter(
        (c) =>
          c.name?.toLowerCase().includes(searchQuery.toLowerCase()) ||
          c.race?.toLowerCase().includes(searchQuery.toLowerCase()),
      )
    : characters;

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
        <Button theme="primary" onClick={() => loadCharacters(currentPage)}>
          🔄 Actualizar
        </Button>
      </HorizontalLayout>

      {/* Results Count */}
      <div className="results-count">
        {filteredCharacters.length === 0 ? (
          <span>😢 No se encontraron guerreros</span>
        ) : (
          <span>
            ⚡ Mostrando {filteredCharacters.length} de {totalItems}{" "}
            guerrero(s) — Página {currentPage} de {totalPages}
          </span>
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

      {/* Pagination Buttons */}
      <div className="pagination-controls">
        <Button
          theme="secondary"
          disabled={!hasFirst || currentPage === 1}
          onClick={goToFirst}
        >
          ⏮ First
        </Button>
        <Button
          theme="secondary"
          disabled={!hasPrevious}
          onClick={goToPrevious}
        >
          ◀ Previous
        </Button>
        <span className="page-indicator">
          {currentPage} / {totalPages}
        </span>
        <Button theme="secondary" disabled={!hasNext} onClick={goToNext}>
          Next ▶
        </Button>
        <Button
          theme="secondary"
          disabled={!hasLast || currentPage === totalPages}
          onClick={goToLast}
        >
          Last ⏭
        </Button>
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
