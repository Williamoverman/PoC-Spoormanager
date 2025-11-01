package nl.saxion.cds.application.frame;

import nl.saxion.cds.application.Station;
import nl.saxion.cds.collection.SaxList;

public class Utils {
    /**
     * check if a given point lies inside box
     * @param targetX x coordiante of poit
     * @param targetY y coordinate of point
     * @param boxStartX left edge of box
     * @param boxStartY top edge of box
     * @param boxEndX right edge of box
     * @param boxEndY bottom edge of box
     * @return true or false based on if its in or not
     */
    public static boolean areCoordinatesWithinBox(int targetX, int targetY, int boxStartX, int boxStartY, int boxEndX, int boxEndY) {
        boolean intersectsX = targetX >= boxStartX && targetX <= boxEndX;
        boolean intersectsY = targetY >= boxStartY && targetY <= boxEndY;
        return intersectsX && intersectsY;
    }

    /**
     * create buttons for a list of stations
     * @param stations buttons to create
     * @param startX x location
     * @param startY y location
     * @param buttonWidth width
     * @param buttonHeight height
     * @param spacing button spacing
     * @param callback function  that happens on button press
     * @return all buttons
     */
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

    /**
     * validate search input for string station
     * @param input string input
     * @return error message or null
     */
    public static String validateSearchInput(String input) {
        if (input == null || input.trim().isEmpty())
            return "Voer een station naam in.";
        return null;
    }

    /**
     * produces message based on search results
     * @param matches list of stations that match the search
     * @return message
     */
    public static String getSearchResultMessage(SaxList<Station> matches) {
        if (matches == null || matches.getSize() == 0)
            return "Geen station gevonden met die naam.";
        return "";
    }

    /**
     * forward mouse event to every button in the list
     * @param buttons list of buttons to receive the event
     * @param mouseEvent the event to dispatch
     */
    public static void dispatchMouseEventToButtons(SaxList<Button> buttons, nl.saxion.app.interaction.MouseEvent mouseEvent) {
        for (int i = 0; i < buttons.getSize(); i++) {
            buttons.getElementAt(i).onWindowMouseEvent(mouseEvent);
        }
    }

    /**
     * callback interface used when station button is selected
     */
    public interface StationSelectionCallback {
        void onStationSelected(Station station);
    }
}
