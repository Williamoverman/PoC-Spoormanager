package nl.saxion.cds.application.frame;

import nl.saxion.app.SaxionApp;
import nl.saxion.app.interaction.KeyboardEvent;
import nl.saxion.app.interaction.MouseEvent;
import nl.saxion.cds.application.panel.*;

public class Menu extends Item {
    private static final int BUTTON_WIDTH = 250;
    private static final int BUTTON_HEIGHT = 50;

    private Button goToMapButton;
    private StationInformationPanel informationPanel;

    private int windowWidth;
    private int windowHeight;

    public Menu(StationInformationPanel informationPanel) {
        this.informationPanel = informationPanel;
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

        goToMapButton = new Button(
                getX(),
                getY(),
                BUTTON_WIDTH,
                BUTTON_HEIGHT,
                "Station Informatie",
                this::goToMapPanel
        );
    }

    private void goToMapPanel() {
        this.setVisible(false);
        informationPanel.setVisible(true);
    }

    @Override
    public void draw() {
        SaxionApp.drawText("Hoofdmenu", windowWidth - (windowWidth / 3), windowHeight / 2 - 100, 30);
        goToMapButton.draw();
    }

    @Override
    public void onWindowMouseEvent(MouseEvent mouseEvent) {
        if (goToMapButton != null) {
            goToMapButton.onWindowMouseEvent(mouseEvent);
        }
    }

    @Override
    public void onWindowKeyboardEvent(KeyboardEvent keyboardEvent) {
    }
}