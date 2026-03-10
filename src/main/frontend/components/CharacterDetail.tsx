import { Dialog } from '@vaadin/react-components/Dialog';
import { Button } from '@vaadin/react-components/Button';
import  CharacterDTO from "Frontend/generated/com/geovannycode/dto/CharacterDTO";
import './CharacterDetail.css';

interface CharacterDetailProps {
    character: CharacterDTO;
    onClose: () => void;
}

export default function CharacterDetail({ character, onClose }: CharacterDetailProps) {
    return (
        <Dialog
            opened={true}
            onOpenedChanged={(e) => {
                if (!e.detail.value) onClose();
            }}
            headerTitle={`🐉 ${character.name}`}
            className="character-detail-dialog"
        >
            <div className="detail-content">
                <div className="detail-image-container">
                    <img
                        src={character.image}
                        alt={character.name}
                        className="detail-image"
                    />
                </div>

                <div className="detail-info">
                    <div className="info-row">
                        <span className="info-label">🧬 Raza:</span>
                        <span className="info-value">{character.race || 'Desconocida'}</span>
                    </div>

                    <div className="info-row">
                        <span className="info-label">⚥ Género:</span>
                        <span className="info-value">{character.gender || 'Desconocido'}</span>
                    </div>

                    <div className="info-row">
                        <span className="info-label">⚡ Ki Base:</span>
                        <span className="info-value power-value">
                            {character.ki || 'Desconocido'}
                        </span>
                    </div>

                    <div className="info-row">
                        <span className="info-label">💥 Total Ki:</span>
                        <span className="info-value power-value">
                            {character.maxKi || 'Desconocido'}
                        </span>
                    </div>

                    {character.affiliation && (
                        <div className="info-row">
                            <span className="info-label">🛡️ Afiliación:</span>
                            <span className="info-value">{character.affiliation}</span>
                        </div>
                    )}

                    {character.description && (
                        <div className="description-section">
                            <h4>📜 Descripción</h4>
                            <p>{character.description}</p>
                        </div>
                    )}
                </div>
            </div>

            <div slot="footer">
                <Button theme="primary" onClick={onClose}>
                    Cerrar
                </Button>
            </div>
        </Dialog>
    );
}