package nl.saxion.cds;

import java.awt.*;

public class Menu extends Item {
    private Button getStationInformation;

    private final int buttonWidth = 400;
    private final int buttonHeight = 70;

    @Override
    public void onInit(int windowWidth, int windowHeight) {
        x = (windowWidth / 2) - (buttonWidth / 2);
        y = (windowHeight / 2) - (buttonHeight / 2);

        getStationInformation = new Button(x, y, buttonWidth, buttonHeight,"Nieuw spel: 1 speler",);
    }

    @Override
    public void draw() {

    }
}
