package nl.saxion.cds.application.frame;

import nl.saxion.cds.application.Station;
import nl.saxion.cds.collection.SaxList;

public class Utils {
    public static SaxList<Station> findStations(SaxList<Station> stations, String input) {
        SaxList<Station> matches = new SaxList<>();
        for (int i = 0; i < stations.getSize(); i++) {
            Station station = stations.getElementAt(i);
            if (station.name().toLowerCase().startsWith(input.toLowerCase())) {
                matches.addElement(station);
            }
        }
        return matches;
    }

    public static boolean areCoordinatesWithinBox(int targetX, int targetY, int boxStartX, int boxStartY, int boxEndX, int boxEndY) {
        boolean intersectsX = targetX >= boxStartX && targetX <= boxEndX;
        boolean intersectsY = targetY >= boxStartY && targetY <= boxEndY;
        return intersectsX && intersectsY;
    }

    public static int calculateImageScale(int originalSize, int percentage) {
        return (originalSize * percentage) / 100;
    }

    public static SaxList<Button> createButtonList(SaxList<Station> stations, int startX, int startY, int buttonWidth, int buttonHeight, int spacing, StationSelectionCallback callback) {
        SaxList<Button> buttons = new SaxList<>();
        for (int i = 0; i < stations.getSize(); i++) {
            Station station = stations.getElementAt(i);
            Button btn = new Button(
                    startX,
                    startY + (i * (buttonHeight + spacing)),
                    buttonWidth,
                    buttonHeight,
                    station.code() + " - " + station.name(),
                    () -> callback.onStationSelected(station)
            );
            buttons.addElement(btn);
        }
        return buttons;
    }

    public static String validateSearchInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "Voer een station naam in.";
        }
        return null;
    }

    public static String getSearchResultMessage(SaxList<Station> matches) {
        if (matches == null || matches.getSize() == 0) {
            return "Geen station gevonden met die naam.";
        }
        return "";
    }

    public static void dispatchMouseEventToButtons(SaxList<Button> buttons, nl.saxion.app.interaction.MouseEvent mouseEvent) {
        for (int i = 0; i < buttons.getSize(); i++) {
            buttons.getElementAt(i).onWindowMouseEvent(mouseEvent);
        }
    }

    public interface StationSelectionCallback {
        void onStationSelected(Station station);
    }
}
