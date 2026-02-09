package com.geovannycode.views;

import com.geovannycode.views.dashboard.DashboardView;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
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

        H1 logo = new H1("🐉 Dragon Ball Vaadin");

        logo.addClassNames(
                LumoUtility.FontSize.LARGE,
                LumoUtility.Margin.MEDIUM);

        logo.getStyle()
                .set("background", "linear-gradient(45deg, #ff6b35, #f7931e)")
                .set("-webkit-background-clip", "text")
                .set("-webkit-text-fill-color", "transparent");

        DrawerToggle toggle = new DrawerToggle();

        Span badge = new Span("Workshop");
        badge.getElement().getThemeList().add("badge");
        badge.getElement().getThemeList().add("success");

        HorizontalLayout header = new HorizontalLayout(toggle, logo, badge);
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

        addToDrawer(nav);
    }

}
