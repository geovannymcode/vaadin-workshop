import CharacterDTO from 'Frontend/generated/com/geovannycode/dto/CharacterDTO';
import './CharacterCard.css';

interface CharacterCardProps {
    character: CharacterDTO;
    onClick: () => void;
}

export default function CharacterCard({ character, onClick }: CharacterCardProps) {
    const getRaceColor = (race: string | null | undefined) => {
        if (!race) return '#6c757d';
        if (race.toLowerCase().includes('saiyan')) return '#e8a020';
        if (race.toLowerCase().includes('human')) return '#4a90e2';
        if (race.toLowerCase().includes('namekian')) return '#52b788';
        if (race.toLowerCase().includes('frieza')) return '#9d4edd';
        if (race.toLowerCase().includes('android')) return '#e74c3c';
        return '#9d4edd';
    };

    const formatKi = (ki: string | null | undefined) => {
        if (!ki || ki === 'unknown') return 'Desconocido';
        return ki;
    };

    return (
        <div className="character-card" onClick={onClick}>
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

                <span
                    className="race-gender"
                    style={{ color: getRaceColor(character.race) }}
                >
                    {character.race || 'Unknown'} - {character.gender || 'Unknown'}
                </span>

                <div className="stat-row">
                    <span className="stat-label">Base Ki:</span>
                    <span className="stat-value">{formatKi(character.ki)}</span>
                </div>

                <div className="stat-row">
                    <span className="stat-label">Total Ki:</span>
                    <span className="stat-value">{formatKi(character.maxKi)}</span>
                </div>

                {character.affiliation && (
                    <div className="stat-row">
                        <span className="stat-label">Afiliation:</span>
                        <span className="stat-value affiliation-value">
                            {character.affiliation}
                        </span>
                    </div>
                )}
            </div>
        </div>
    );
}