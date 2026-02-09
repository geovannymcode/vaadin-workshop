package com.geovannycode.views.dashboard;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.geovannycode.dto.DashboardStats;
import com.geovannycode.services.DragonBallService;
import com.geovannycode.views.MainLayout;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.theme.lumo.LumoUtility;
import com.geovannycode.dto.Character;

@Route(value = "", layout = MainLayout.class)
@PageTitle("Dashboard Dragon Ball | GeoLabs")
public class DashboardView extends VerticalLayout {
    
    private final DragonBallService dbService;

    public DashboardView(@Autowired DragonBallService dbService) {
        this.dbService = dbService;

        addClassName("dashboard-view");
        setSpacing(true);
        setPadding(true);

        add(
            createPageHeader(),
            createMetricsCards(),
            createCharts()
        );
    }

    private Component createPageHeader() {
        H2 title = new H2("🐉 Dashboard de Guerreros Z");

        Button refreshBtn = new Button("Actualizar Poder",
            new Icon(VaadinIcon.REFRESH));
        refreshBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        refreshBtn.addClickListener(e -> refreshData());

        HorizontalLayout header = new HorizontalLayout(title, refreshBtn);
        header.setWidthFull();
        header.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);
        header.setAlignItems(FlexComponent.Alignment.CENTER);

        return header;
    }

    private void refreshData() {
        Notification notification = Notification.show(
            "🐉 ¡Datos actualizados! El poder ha aumentado",
            3000,
            Notification.Position.TOP_END
        );
        notification.addThemeVariants(NotificationVariant.LUMO_SUCCESS);

        removeAll();
        add(
            createPageHeader(),
            createMetricsCards(),
            createCharts()
        );
    }

    private Component createMetricsCards() {
        DashboardStats stats = dbService.getDashboardStats();

        HorizontalLayout cards = new HorizontalLayout();
        cards.setWidthFull();
        cards.addClassName("metrics-cards");

        cards.add(
            createMetricCard("Guerreros",
                String.valueOf(stats.totalCharacters()),
                "Total", VaadinIcon.USERS, "primary"),
            createMetricCard("Saiyans",
                String.valueOf(stats.saiyans()),
                "Legendarios", VaadinIcon.FIRE, "success"),
            createMetricCard("Humanos",
                String.valueOf(stats.earthlings()),
                "De la Tierra", VaadinIcon.GLOBE, "contrast"),
            createMetricCard("Poder Promedio",
                formatPower(stats.avgPower()),
                "Ki Level", VaadinIcon.TRENDING_UP, "error")
        );

        return cards;
    }

    private Component createMetricCard(String title, String value,
                                       String subtitle, VaadinIcon iconType,
                                       String theme) {
        Div card = new Div();
        card.addClassNames(
            "metric-card",
            LumoUtility.Padding.LARGE,
            LumoUtility.BorderRadius.MEDIUM
        );
        card.getStyle()
            .set("background", "var(--lumo-base-color)")
            .set("border", "2px solid var(--lumo-contrast-10pct)")
            .set("box-shadow", "var(--lumo-box-shadow-m)")
            .set("flex", "1")
            .set("min-width", "200px");

        Icon icon = iconType.create();
        icon.setSize("48px");
        icon.getStyle().set("color", getThemeColor(theme));

        Span titleSpan = new Span(title);
        titleSpan.addClassName(LumoUtility.FontSize.SMALL);
        titleSpan.getStyle().set("color", "var(--lumo-secondary-text-color)");

        H2 valueH2 = new H2(value);
        valueH2.getStyle()
            .set("margin", "8px 0")
            .set("color", getThemeColor(theme));

        Span subtitleSpan = new Span(subtitle);
        subtitleSpan.addClassName(LumoUtility.FontSize.XSMALL);
        subtitleSpan.getStyle().set("color", "var(--lumo-tertiary-text-color)");

        VerticalLayout content = new VerticalLayout(
            icon, titleSpan, valueH2, subtitleSpan
        );
        content.setSpacing(false);
        content.setPadding(false);
        content.setAlignItems(FlexComponent.Alignment.START);

        card.add(content);
        return card;
    }

    private String getThemeColor(String theme) {
        return switch (theme) {
            case "success" -> "var(--lumo-success-color)";
            case "error" -> "var(--lumo-error-color)";
            case "primary" -> "var(--lumo-primary-color)";
            default -> "var(--lumo-contrast-60pct)";
        };
    }

    private String formatPower(double power) {
        if (power >= 1_000_000) {
            return String.format("%.1fM", power / 1_000_000);
        } else if (power >= 1_000) {
            return String.format("%.1fK", power / 1_000);
        }
        return String.format("%.0f", power);
    }

    private Component createCharts() {
    HorizontalLayout charts = new HorizontalLayout();
    charts.setWidthFull();
    charts.setSpacing(true);

    charts.add(
        createRaceDistributionChart(),
        createPowerLevelsChart()
    );

    return charts;
}

 
private Component createRaceDistributionChart() {
    VerticalLayout container = new VerticalLayout();
    container.addClassNames(
        LumoUtility.Padding.LARGE,
        LumoUtility.BorderRadius.MEDIUM
    );
    container.getStyle()
        .set("background", "var(--lumo-base-color)")
        .set("border", "2px solid var(--lumo-contrast-10pct)")
        .set("box-shadow", "var(--lumo-box-shadow-m)")
        .set("flex", "1");

    H2 title = new H2("📊 Distribución por Raza");
    title.addClassName(LumoUtility.FontSize.MEDIUM);
    container.add(title);

    DashboardStats stats = dbService.getDashboardStats();
    int total = stats.totalCharacters();
    int otros = total - stats.saiyans() - stats.earthlings();

    container.add(
        createBar("Saiyans", stats.saiyans(), total, "var(--lumo-primary-color)"),
        createBar("Humanos", stats.earthlings(), total, "var(--lumo-success-color)"),
        createBar("Otros", otros, total, "var(--lumo-contrast-50pct)")
    );

    return container;
}

private Component createBar(String label, int value, int total, String color) {
    double percentage = total > 0 ? (value * 100.0 / total) : 0;

    Span labelSpan = new Span(label + " (" + value + ")");
    labelSpan.addClassName(LumoUtility.FontSize.SMALL);

    Div track = new Div();
    track.setWidthFull();
    track.setHeight("24px");
    track.getStyle()
        .set("background", "var(--lumo-contrast-10pct)")
        .set("border-radius", "12px")
        .set("overflow", "hidden");

    Div fill = new Div();
    fill.setHeight("100%");
    fill.getStyle()
        .set("width", String.format("%.1f%%", percentage))
        .set("background", color)
        .set("border-radius", "12px");

    track.add(fill);

    Span percentSpan = new Span(String.format("%.0f%%", percentage));
    percentSpan.addClassName(LumoUtility.FontSize.XSMALL);
    percentSpan.getStyle().set("color", "var(--lumo-secondary-text-color)");

    VerticalLayout row = new VerticalLayout(labelSpan, track, percentSpan);
    row.setSpacing(false);
    row.setPadding(false);
    row.getStyle().set("gap", "4px").set("margin-bottom", "12px");

    return row;
}

private Component createPowerLevelsChart() {
    VerticalLayout container = new VerticalLayout();
    container.addClassNames(
        LumoUtility.Padding.LARGE,
        LumoUtility.BorderRadius.MEDIUM
    );
    container.getStyle()
        .set("background", "var(--lumo-base-color)")
        .set("border", "2px solid var(--lumo-contrast-10pct)")
        .set("box-shadow", "var(--lumo-box-shadow-m)")
        .set("flex", "1");

    H2 title = new H2("⚡ Top 5 Guerreros por Poder");
    title.addClassName(LumoUtility.FontSize.MEDIUM);
    container.add(title);

    List<Character> characters = dbService.getCharacters(1, 10);

    // Parsear ki y ordenar por poder descendente, tomar top 5
    List<Character> top5 = characters.stream()
        .filter(c -> c.maxKi() != null && !c.maxKi().isEmpty())
        .sorted((a, b) -> Long.compare(parseKi(b.maxKi()), parseKi(a.maxKi())))
        .limit(5)
        .toList();

    long maxPower = top5.isEmpty() ? 1 : parseKi(top5.get(0).maxKi());

    String[] colors = {
        "var(--lumo-primary-color)",
        "var(--lumo-primary-color-50pct)",
        "var(--lumo-success-color)",
        "var(--lumo-success-color-50pct)",
        "var(--lumo-error-color)"
    };

    for (int i = 0; i < top5.size(); i++) {
        Character c = top5.get(i);
        long power = parseKi(c.maxKi());
        container.add(createPowerBar(c.name(), power, maxPower, colors[i % colors.length]));
    }

    return container;
}

private Component createPowerBar(String name, long power, long maxPower, String color) {
    double percentage = maxPower > 0 ? (power * 100.0 / maxPower) : 0;

    HorizontalLayout labelRow = new HorizontalLayout();
    labelRow.setWidthFull();
    labelRow.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);
    labelRow.setPadding(false);

    Span nameSpan = new Span(name);
    nameSpan.addClassName(LumoUtility.FontSize.SMALL);

    Span powerSpan = new Span(formatPower(power));
    powerSpan.addClassName(LumoUtility.FontSize.XSMALL);
    powerSpan.getStyle().set("color", "var(--lumo-secondary-text-color)");

    labelRow.add(nameSpan, powerSpan);

    Div track = new Div();
    track.setWidthFull();
    track.setHeight("20px");
    track.getStyle()
        .set("background", "var(--lumo-contrast-10pct)")
        .set("border-radius", "10px")
        .set("overflow", "hidden");

    Div fill = new Div();
    fill.setHeight("100%");
    fill.getStyle()
        .set("width", String.format("%.1f%%", percentage))
        .set("background", color)
        .set("border-radius", "10px");

    track.add(fill);

    VerticalLayout row = new VerticalLayout(labelRow, track);
    row.setSpacing(false);
    row.setPadding(false);
    row.getStyle().set("gap", "4px").set("margin-bottom", "8px");

    return row;
}

private long parseKi(String ki) {
    if (ki == null || ki.isEmpty()) return 0;
    try {
        return Long.parseLong(ki.replaceAll("[^0-9]", ""));
    } catch (NumberFormatException e) {
        return 0;
    }
}
   
}
