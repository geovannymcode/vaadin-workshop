package com.geovannycode.views;

import com.geovannycode.views.dashboard.DashboardView;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.theme.lumo.LumoUtility;
import com.vaadin.flow.component.icon.VaadinIcon;

@PageTitle("Dragon Ball Vaadin App")
public class MainLayout extends AppLayout {

    public MainLayout() {
        createHeader();
        createDrawer();
    }

    private void createHeader() {
        DrawerToggle toggle = new DrawerToggle();

        Span dragonEmoji = new Span("🐉");
        dragonEmoji.getStyle()
                .set("font-size", "1.5rem");

        Span logoText = new Span("Dragon Ball");
        logoText.getStyle()
                .set("font-size", "var(--lumo-font-size-l)")
                .set("font-weight", "700")
                .set("color", "var(--lumo-primary-text-color)");

        Span vaadinText = new Span("Vaadin");
        vaadinText.getStyle()
                .set("font-size", "var(--lumo-font-size-l)")
                .set("font-weight", "700")
                .set("color", "#f7931e");

        HorizontalLayout logoGroup = new HorizontalLayout(dragonEmoji, logoText, vaadinText);
        logoGroup.setSpacing(false);
        logoGroup.setAlignItems(FlexComponent.Alignment.CENTER);
        logoGroup.getStyle().set("gap", "0.4rem");

        Span badge = new Span("Workshop");
        badge.getStyle()
                .set("background", "linear-gradient(135deg, #ff6b35, #f7931e)")
                .set("color", "white")
                .set("padding", "0.2em 0.75em")
                .set("border-radius", "20px")
                .set("font-size", "var(--lumo-font-size-xs)")
                .set("font-weight", "600")
                .set("letter-spacing", "0.5px")
                .set("text-transform", "uppercase");

        HorizontalLayout header = new HorizontalLayout(toggle, logoGroup, badge);
        header.setDefaultVerticalComponentAlignment(
                FlexComponent.Alignment.CENTER);
        header.setWidthFull();
        header.addClassNames(
                LumoUtility.Padding.Vertical.NONE,
                LumoUtility.Padding.Horizontal.MEDIUM);

        addToNavbar(header);
    }

    private void createDrawer() {
        SideNav nav = new SideNav();

        SideNavItem dashboardItem = new SideNavItem("Dashboard", DashboardView.class);
        dashboardItem.setPrefixComponent(VaadinIcon.DASHBOARD.create());
        nav.addItem(dashboardItem);

        SideNavItem charactersItem = new SideNavItem("Personajes", "characters-view");
        charactersItem.setPrefixComponent(VaadinIcon.USERS.create());
        nav.addItem(charactersItem);

        SideNavItem aboutItem = new SideNavItem("About", "about-view");
        aboutItem.setPrefixComponent(VaadinIcon.INFO_CIRCLE.create());
        nav.addItem(aboutItem);

        addToDrawer(nav);
    }

}
