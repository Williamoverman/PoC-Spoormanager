package nl.saxion.cds.application.frame;

import nl.saxion.app.SaxionApp;
import nl.saxion.app.interaction.GameLoop;
import nl.saxion.app.interaction.KeyboardEvent;
import nl.saxion.app.interaction.MouseEvent;
import nl.saxion.cds.collection.SaxList;

public class ExtendedGameLoop implements GameLoop {
    protected final SaxList<Item> items = new SaxList<>();
    private final int windowWidth;
    private final int windowHeight;

    public ExtendedGameLoop(int windowWidth, int windowHeight) {
        this.windowWidth = windowWidth;
        this.windowHeight = windowHeight;
    }

    @Override
    public void init() {
        for (Item item : items) {
            item.onInit(windowWidth, windowHeight);
        }
    }

    @Override
    public void loop() {
        SaxionApp.clear();

        SaxionApp.drawImage("resources/Nederland.png", 0, 0, (1621 * 40) / 100, (1920 * 40) / 100);

        for (Item item : items) {
            if (item.getVisible()) {
                item.draw();
            }
        }
    }

    @Override
    public void keyboardEvent(KeyboardEvent keyboardEvent) {
        for (Item item : items) {
            item.onWindowKeyboardEvent(keyboardEvent);
        }
    }

    @Override
    public void mouseEvent(MouseEvent mouseEvent) {
        for (Item item : items) {
            item.onWindowMouseEvent(mouseEvent);
        }
    }

    public void addItem(Item item) {
        items.addElement(item);
        item.onInit(windowWidth, windowHeight);
    }
}
