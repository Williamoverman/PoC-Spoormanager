package nl.saxion.cds;

import nl.saxion.app.interaction.GameLoop;
import nl.saxion.app.interaction.KeyboardEvent;
import nl.saxion.app.interaction.MouseEvent;
import nl.saxion.cds.collection.SaxList;

public class ExtendedGameLoop implements GameLoop {
    private final SaxList<Button> buttons = new SaxList<>();
    private final int windowWidth;
    private final int windowHeight;

    public ExtendedGameLoop(int windowWidth, int windowHeight) {
        this.windowWidth = windowWidth;
        this.windowHeight = windowHeight;
    }

    @Override
    public void init() {
        for (Button button : buttons) {
            button.onInit(windowWidth, windowHeight);
        }
    }

    @Override
    public void loop() {

    }

    @Override
    public void keyboardEvent(KeyboardEvent keyboardEvent) {

    }

    @Override
    public void mouseEvent(MouseEvent mouseEvent) {

    }
}
