package nl.saxion.cds.application.frame;

import nl.saxion.app.interaction.KeyboardEvent;
import nl.saxion.app.interaction.MouseEvent;

public abstract class Item {
    protected int windowWidth;
    protected int windowHeight;

    private boolean visible = true;
    public boolean getVisible() {
        return visible;
    }
    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    private int x;
    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }

    private int y;
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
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
