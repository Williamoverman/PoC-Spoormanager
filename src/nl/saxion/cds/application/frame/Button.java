package nl.saxion.cds.application.frame;

import nl.saxion.app.SaxionApp;
import nl.saxion.app.interaction.MouseEvent;

import java.awt.*;

import static nl.saxion.cds.application.frame.Utils.*;

public class Button extends Item {
    private final int width;
    private final int height;
    private final String text;
    private final int fontSize = 20;
    private Runnable onClick;

    public Button(int x, int y, int width, int height, String text, Runnable onClick) {
        setX(x);
        setY(y);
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
        SaxionApp.setBorderColor(Color.black);
        SaxionApp.setFill(Color.darkGray);
        SaxionApp.setBorderSize(1);
        SaxionApp.drawRectangle(getX(), getY(), width, height);

        int textY = getY() + (height / 2) - (fontSize / 2);
        int textX = getX() + (width / 2) - ((text.length() * fontSize) / 5);

        SaxionApp.setTextDrawingColor(Color.white);
        SaxionApp.drawText(text, textX, textY, fontSize);
    }

    @Override
    public void onWindowMouseEvent(MouseEvent mouseEvent) {
        boolean isMouseWithinTheButton = areCoordinatesWithinBox(
                mouseEvent.getX(),
                mouseEvent.getY(),
                getX(),
                getY(),
                getX() + width,
                getY() + height
        );

        if (isMouseWithinTheButton && mouseEvent.isLeftMouseButton() && mouseEvent.isMouseUp())
            onClick(mouseEvent);
    }

    @Override
    public void onInit(int windowWidth, int windowHeight) {
        this.windowWidth = windowWidth;
        this.windowHeight = windowHeight;
    }
}
