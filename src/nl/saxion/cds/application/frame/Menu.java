package nl.saxion.cds.application.frame;

import nl.saxion.app.SaxionApp;
import nl.saxion.app.interaction.KeyboardEvent;
import nl.saxion.app.interaction.MouseEvent;
import nl.saxion.cds.application.panel.*;

public class Menu extends Item {
    private static final int BUTTON_WIDTH = 250;
    private static final int BUTTON_HEIGHT = 50;

    private Button goToInfoButton;
    private StationInformationPanel informationPanel;

    private Button goToRouteButton;
    private RoutePanel routePanel;

    private int windowWidth;
    private int windowHeight;

    public Menu(StationInformationPanel informationPanel, RoutePanel routePanel) {
        this.informationPanel = informationPanel;
        this.routePanel = routePanel;
    }

    @Override
    public void onInit(int windowWidth, int windowHeight) {
        this.windowWidth = windowWidth;
        this.windowHeight = windowHeight;
        initializeComponents();
    }

    private void initializeComponents() {
        setX(windowWidth - (windowWidth / 4) - BUTTON_WIDTH / 2);
        setY(windowHeight / 2 - BUTTON_HEIGHT / 2);

        goToInfoButton = new Button(
                getX(),
                getY(),
                BUTTON_WIDTH,
                BUTTON_HEIGHT,
                "Station Informatie",
                this::goToInfoPanel
        );

        goToRouteButton = new Button(
                getX(),
                getY() - 100,
                BUTTON_WIDTH,
                BUTTON_HEIGHT,
                "Routes",
                this::goToRoutePanel
        );
    }

    private void goToInfoPanel() {
        this.setVisible(false);
        informationPanel.setVisible(true);
    }

    private void goToRoutePanel() {
        this.setVisible(false);
        routePanel.setVisible(true);
    }

    @Override
    public void draw() {
        SaxionApp.drawText("Hoofdmenu", windowWidth - (windowWidth / 3), windowHeight / 2 - 100, 30);
        goToInfoButton.draw();
        goToRouteButton.draw();
    }

    @Override
    public void onWindowMouseEvent(MouseEvent mouseEvent) {
        goToInfoButton.onWindowMouseEvent(mouseEvent);
        goToRouteButton.onWindowMouseEvent(mouseEvent);
    }

    @Override
    public void onWindowKeyboardEvent(KeyboardEvent keyboardEvent) {
    }
}