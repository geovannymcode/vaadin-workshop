import { AppLayout } from "@vaadin/react-components/AppLayout";
import { DrawerToggle } from "@vaadin/react-components/DrawerToggle";
import { Icon } from "@vaadin/react-components/Icon";
import { Outlet, useLocation, useNavigate } from "react-router";
import "@vaadin/icons";
import "./@layout.css";

export default function MainLayout() {
  const navigate = useNavigate();
  const location = useLocation();

  const navItems = [
    { path: "/", label: "Dashboard", icon: "vaadin:dashboard", flow: true },
    { path: "/characters-view", label: "Personajes", icon: "vaadin:users", flow: false },
    { path: "/about-view", label: "About", icon: "vaadin:info-circle", flow: false },
  ];

  return (
    <AppLayout primarySection="drawer">
      <div slot="navbar" className="navbar-content">
        <DrawerToggle />
        <div className="logo-group">
          <span className="logo-emoji">🐉</span>
          <span className="logo-text">Dragon Ball</span>
          <span className="logo-accent">Vaadin</span>
        </div>
        <span className="navbar-badge">Workshop</span>
      </div>

      <nav slot="drawer" className="drawer-content">
        {navItems.map((item) => (
          <a
            key={item.path}
            href={item.path}
            className={`nav-link ${location.pathname === item.path ? "active" : ""}`}
            onClick={(e) => {
              if (item.flow) {
                // Flow views need full page navigation
                return;
              }
              e.preventDefault();
              navigate(item.path);
            }}
          >
            <Icon icon={item.icon} />
            <span>{item.label}</span>
          </a>
        ))}
      </nav>

      <div className="main-content">
        <Outlet />
      </div>
    </AppLayout>
  );
}
