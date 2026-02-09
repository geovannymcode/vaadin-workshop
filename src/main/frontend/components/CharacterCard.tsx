import { Card } from '@vaadin/react-components/Card';
import CharacterDTO from 'Frontend/generated/com/geovannycode/dto/CharacterDTO';
import './CharacterCard.css';

interface CharacterCardProps {
    character: CharacterDTO;
    onClick: () => void;
}

export default function CharacterCard({ character, onClick }: CharacterCardProps) {
    const getRaceColor = (race: string | null) => {
        if (!race) return '#6c757d';
        if (race.toLowerCase().includes('saiyan')) return '#ff6b35';
        if (race.toLowerCase().includes('human')) return '#4a90e2';
        if (race.toLowerCase().includes('namekian')) return '#52b788';
        return '#9d4edd';
    };

    const formatKi = (ki: string | null | undefined) => {
    if (!ki || ki === 'unknown') return 'Desconocido';
    return ki;
};

    return (
        <Card className="character-card" onClick={onClick}>
            <div className="card-content">
                {/* Image */}
                <div className="character-image-container">
                    <img
                        src={character.image}
                        alt={character.name}
                        className="character-image"
                        onError={(e) => {
                            (e.target as HTMLImageElement).src =
                                'https://via.placeholder.com/150?text=No+Image';
                        }}
                    />
                </div>

                {/* Info */}
                <div className="character-info">
                    <h3 className="character-name">{character.name}</h3>

                    {character.race && (
                        <span
                            className="race-badge"
                            style={{ backgroundColor: getRaceColor(character.race) }}
                        >
                            {character.race}
                        </span>
                    )}

                    <div className="ki-info">
                        <span className="ki-label">⚡ Poder:</span>
                        <span className="ki-value">{formatKi(character.ki)}</span>
                    </div>

                    {character.affiliation && (
                        <div className="affiliation">
                            <span className="affiliation-label">🛡️ Afiliación:</span>
                            <span className="affiliation-value">
                                {character.affiliation}
                            </span>
                        </div>
                    )}
                </div>
            </div>
        </Card>
    );
}