package nl.saxion.cds;

import nl.saxion.app.SaxionApp;
import nl.saxion.app.interaction.MouseEvent;

import java.awt.*;

public class Button extends Item {
    private final int width;
    private final int height;
    private final String text;
    private final int fontSize = 6;
    private Runnable onClick;

    public Button(int x, int y, int width, int height, String text, Runnable onClick) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.text = text;
        this.onClick = onClick;
    }

    public void onClick(MouseEvent mouseEvent) {
        onClick.run();
    }

    @Override
    public void draw() {
        SaxionApp.setBorderColor(Color.white);
        SaxionApp.setBorderSize(fontSize);

        SaxionApp.drawRectangle(x, y, width, height);

        int textY = (y + (height / 2)) - 6 / 2;
        int textX = (int) ((x + (width / 2)) - ((text.length() * 6) / 4.7));

        SaxionApp.setTextDrawingColor(Color.white);
        SaxionApp.drawText(text, textX, textY, fontSize);
    }

    @Override
    public void onWindowMouseEvent(MouseEvent mouseEvent) {
        boolean isMouseWithinTheButton = areCoordinatesWithinBox(
                mouseEvent.getX(),
                mouseEvent.getY(),
                x,
                y,
                x + width,
                y + height
        );

        if (isMouseWithinTheButton && mouseEvent.isLeftMouseButton() && mouseEvent.isMouseUp())
            onClick(mouseEvent);
    }

    @Override
    public void onInit(int windowWidth, int windowHeight) {
        this.windowWidth = windowWidth;
        this.windowHeight = windowHeight;
    }

    private boolean areCoordinatesWithinBox(int targetX, int targetY, int boxStartX, int boxStartY, int boxEndX, int boxEndY)
    {
        boolean intersectsX = false;
        boolean intersectsY = false;

        if (targetX >= boxStartX && targetX <= boxEndX)
            intersectsX = true;

        if (targetY >= boxStartY && targetY <= boxEndY)
            intersectsY = true;

        return intersectsX && intersectsY;
    }
}
