package nl.saxion.cds;

import nl.saxion.app.interaction.KeyboardEvent;
import nl.saxion.app.interaction.MouseEvent;

public abstract class Item {
    protected int windowWidth;
    protected int windowHeight;

    protected int x;
    public int getX() {
        return x;
    }


    protected int y;
    public int getY() {
        return y;
    }

    public abstract void draw();

    public void onTick() {};

    public void onWindowMouseEvent(MouseEvent mouseEvent) {}

    public void onWindowKeyboardEvent(KeyboardEvent keyboardEvent) {}

    public void onInit(int windowWidth, int windowHeight) {
        this.windowHeight = windowHeight;
        this.windowWidth = windowWidth;
    }
}
