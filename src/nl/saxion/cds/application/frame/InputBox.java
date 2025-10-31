package nl.saxion.cds.application.frame;

import nl.saxion.app.SaxionApp;
import nl.saxion.app.interaction.KeyboardEvent;
import nl.saxion.app.interaction.MouseEvent;

import java.awt.*;

import static nl.saxion.cds.application.frame.Utils.*;

public class InputBox extends Item {
    private final int width;
    private final int height;
    private final String label;
    private final int fontSize = 20;
    private StringBuilder currentText = new StringBuilder();
    private boolean isActive = false;
    private Runnable onSubmit;

    public InputBox(int x, int y, int width, int height, String label, Runnable onSubmit) {
        setX(x);
        setY(y);
        this.width = width;
        this.height = height;
        this.label = label;
        this.onSubmit = onSubmit;
    }

    public String getText() {
        return currentText.toString();
    }

    public void clearText() {
        currentText = new StringBuilder();
    }

    @Override
    public void draw() {
        SaxionApp.setTextDrawingColor(Color.white);
        SaxionApp.drawText(label, getX(), getY() - 25, fontSize);

        SaxionApp.setBorderColor(isActive ? Color.green : Color.black);
        SaxionApp.setFill(Color.white);
        SaxionApp.setBorderSize(2);
        SaxionApp.drawRectangle(getX(), getY(), width, height);

        int textY = getY() + (height / 2) - (fontSize / 2);
        int textX = getX() + 10;
        SaxionApp.setTextDrawingColor(Color.black);
        SaxionApp.drawText(currentText.toString() + (isActive ? "|" : ""), textX, textY, fontSize);
    }

    @Override
    public void onWindowMouseEvent(MouseEvent mouseEvent) {
        boolean isMouseWithinBox = areCoordinatesWithinBox(
                mouseEvent.getX(),
                mouseEvent.getY(),
                getX(),
                getY(),
                getX() + width,
                getY() + height
        );

        if (mouseEvent.isLeftMouseButton() && mouseEvent.isMouseDown()) {
            isActive = isMouseWithinBox;
        }
    }

    @Override
    public void onWindowKeyboardEvent(KeyboardEvent keyboardEvent) {
        if (!isActive || !keyboardEvent.isKeyPressed()) return;

        int keyCode = keyboardEvent.getKeyCode();

        if (keyCode == KeyboardEvent.VK_BACK_SPACE && currentText.length() > 0) {
            currentText.deleteCharAt(currentText.length() - 1);
        }
        else if (keyCode == KeyboardEvent.VK_ENTER) {
            if (onSubmit != null) {
                onSubmit.run();
            }
        }
        else if (keyCode == KeyboardEvent.VK_SPACE) {
            currentText.append(' ');
        }
        else if (keyCode >= KeyboardEvent.VK_A && keyCode <= KeyboardEvent.VK_Z) {
            char c = (char) keyCode;
            if (!keyboardEvent.isShiftDown()) {
                c = Character.toLowerCase(c);
            }
            currentText.append(c);
        }
        else if (keyCode >= KeyboardEvent.VK_0 && keyCode <= KeyboardEvent.VK_9) {
            currentText.append((char) keyCode);
        }
        else if (keyCode >= KeyboardEvent.VK_NUMPAD0 && keyCode <= KeyboardEvent.VK_NUMPAD9) {
            currentText.append((char) ('0' + (keyCode - KeyboardEvent.VK_NUMPAD0)));
        }
        else if (keyCode == KeyboardEvent.VK_MINUS) {
            currentText.append('-');
        }
        else if (keyCode == KeyboardEvent.VK_PERIOD) {
            currentText.append('.');
        }
        else if (keyCode == KeyboardEvent.VK_COMMA) {
            currentText.append(',');
        }
    }

    @Override
    public void onInit(int windowWidth, int windowHeight) {
        this.windowWidth = windowWidth;
        this.windowHeight = windowHeight;
    }
}