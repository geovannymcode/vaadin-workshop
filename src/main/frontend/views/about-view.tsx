import { Icon } from "@vaadin/react-components/Icon";
import "@vaadin/icons";
import "./about-view.css";

export default function AboutView() {
  const techStack = [
    {
      icon: "vaadin:cogs",
      title: "Spring Boot 4.0",
      description: "Backend robusto con Spring Framework y Java 25",
    },
    {
      icon: "vaadin:desktop",
      title: "Vaadin 25",
      description: "UI híbrida con Flow (Java) + Hilla (React)",
    },
    {
      icon: "vaadin:cloud",
      title: "WebFlux Client",
      description: "Consumo reactivo de la Dragon Ball API",
    },
    {
      icon: "vaadin:users",
      title: "Dragon Ball API",
      description: "API pública con 58+ personajes del universo DB",
    },
  ];

  return (
    <div className="about-view">
      {/* Hero Section */}
      <div className="about-hero">
        <h2 className="about-hero-title">🐉 Dragon Ball Vaadin Workshop</h2>
        <p className="about-hero-desc">
          Aplicación full-stack que demuestra cómo combinar Vaadin Flow
          (vistas server-side en Java) con Vaadin Hilla (vistas client-side en
          React) en una misma aplicación Spring Boot. Consume la API pública de
          Dragon Ball para explorar los guerreros más poderosos del universo.
        </p>
      </div>

      {/* Tech Stack Cards */}
      <div className="about-tech-cards">
        {techStack.map((tech, index) => (
          <div className="about-tech-card" key={index}>
            <Icon icon={tech.icon} className="about-tech-icon" />
            <span className="about-tech-title">{tech.title}</span>
            <span className="about-tech-desc">{tech.description}</span>
          </div>
        ))}
      </div>

      {/* Architecture Section */}
      <div className="about-card">
        <h3 className="about-card-title">🏗 Arquitectura</h3>
        <p>
          La aplicación implementa una arquitectura híbrida Vaadin Flow + Hilla.
          El <strong>Dashboard</strong> está construido con Vaadin Flow
          (server-side Java) mostrando métricas, distribución por raza y ranking
          de poder. El <strong>Explorador de Personajes</strong> usa Hilla con
          React y TypeScript para una experiencia client-side con paginación
          dinámica. El backend consume la{" "}
          <a
            href="https://dragonball-api.com/api"
            target="_blank"
            rel="noopener noreferrer"
          >
            Dragon Ball API
          </a>{" "}
          mediante WebClient de Spring WebFlux, y los endpoints Hilla exponen
          los datos al frontend de forma tipada y segura.
        </p>
      </div>

      {/* Features Section */}
      <div className="about-card">
        <h3 className="about-card-title">⚡ Características</h3>
        <ul className="about-features-list">
          <li>
            <strong>Dashboard interactivo</strong> — Métricas de guerreros,
            Saiyans, Humanos y poder promedio
          </li>
          <li>
            <strong>Distribución por raza</strong> — Gráfico de barras con
            porcentajes
          </li>
          <li>
            <strong>Top 5 guerreros</strong> — Ranking por nivel de Ki máximo
          </li>
          <li>
            <strong>Explorador de personajes</strong> — Grid de tarjetas con
            imagen, raza, Ki y afiliación
          </li>
          <li>
            <strong>Paginación completa</strong> — Navegación First / Previous /
            Next / Last
          </li>
          <li>
            <strong>Detalle en modal</strong> — Información completa de cada
            personaje
          </li>
          <li>
            <strong>Búsqueda</strong> — Filtrado por nombre o raza en tiempo
            real
          </li>
          <li>
            <strong>Docker ready</strong> — Dockerfile multi-stage con Eclipse
            Temurin
          </li>
        </ul>
      </div>

      {/* Author Section */}
      <div className="about-card">
        <h3 className="about-card-title">👨‍💻 Desarrollador</h3>
        <p>
          Desarrollado por <strong>Geovanny Mendoza</strong>, ingeniero de
          software con más de 12 años de experiencia en desarrollo backend con
          Java y Kotlin. Líder del grupo de usuarios de Java en Barranquilla y
          conferencista en eventos como JConf y DevFest.
        </p>
        <a
          href="https://geovannycode.com"
          target="_blank"
          rel="noopener noreferrer"
          className="about-link"
        >
          geovannycode.com
        </a>
      </div>
    </div>
  );
}
