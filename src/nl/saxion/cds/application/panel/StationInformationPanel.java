package nl.saxion.cds.application.panel;

import nl.saxion.app.SaxionApp;
import nl.saxion.cds.application.RailwayNetwork;
import nl.saxion.cds.application.Station;
import nl.saxion.cds.application.frame.*;
import nl.saxion.cds.application.frame.Button;
import nl.saxion.cds.application.frame.Menu;
import nl.saxion.cds.collection.SaxList;

import java.awt.*;

import static nl.saxion.cds.application.frame.Utils.*;

public class StationInformationPanel extends Item {
    private static final int BUTTON_WIDTH = 250;
    private static final int BUTTON_HEIGHT = 50;
    private static final int SELECTION_BUTTON_SPACING = 5;
    private Menu menuToShow;

    private final RailwayNetwork network;

    private Button backButton;
    private Button searchButton;
    private InputBox input;
    private SaxList<Button> selectionButtons = new SaxList<>();

    private SaxList<Station> currentMatches;
    private Station selectedStation;
    private String resultMessage = "";

    public StationInformationPanel(RailwayNetwork network) {
        this.network = network;
    }

    @Override
    public void onInit(int windowWidth, int windowHeight) {
        int centerX = windowWidth / 2;
        int inputY = BUTTON_HEIGHT + 10;

        input = new InputBox(centerX, inputY, BUTTON_WIDTH, BUTTON_HEIGHT, "Voer tekst in:", this::handleStationSearch);
        searchButton = new Button(windowWidth - BUTTON_WIDTH - 20, inputY, BUTTON_WIDTH, BUTTON_HEIGHT, "Zoek Station", this::handleStationSearch);
        backButton = new Button(windowWidth - BUTTON_WIDTH - 20, windowHeight - BUTTON_HEIGHT - 20, BUTTON_WIDTH, BUTTON_HEIGHT, "Terug naar Menu", this::goBackToMenu);
    }

    public void setMenu(Menu menu) {
        this.menuToShow = menu;
    }

    private void goBackToMenu() {
        this.setVisible(false);
        menuToShow.setVisible(true);
    }

    /**
     * handles the station search
     */
    private void handleStationSearch() {
        resetSearchState();

        String inputText = input.getText();
        String validationError = validateSearchInput(inputText);

        if (validationError != null) {
            resultMessage = validationError;
            return;
        }

        currentMatches = network.searchStations(inputText);
        resultMessage = getSearchResultMessage(currentMatches);

        if (currentMatches.getSize() == 1) {
            selectedStation = currentMatches.getElementAt(0);
        } else if (currentMatches.getSize() > 1) {
            createSelectionButtons();
        }
    }

    private void resetSearchState() {
        currentMatches = null;
        selectedStation = null;
        resultMessage = "";
        selectionButtons.clear();
    }

    /**
     * creates a vertical list of buttons based on search results
     */
    private void createSelectionButtons() {
        int rightX = input.getX();
        int startY = 150;
        selectionButtons = createButtonList(
                currentMatches,
                rightX,
                startY,
                BUTTON_WIDTH,
                BUTTON_HEIGHT / 2,
                SELECTION_BUTTON_SPACING,
                this::selectStation
        );
    }

    /**
     * callback for when a station is selected
     * @param station chosen station
     */
    private void selectStation(Station station) {
        selectedStation = station;
        currentMatches = null;
        selectionButtons.clear();
    }

    @Override
    public void draw() {
        backButton.draw();
        searchButton.draw();
        input.draw();

        if (!resultMessage.isEmpty()) {
            SaxionApp.setTextDrawingColor(Color.RED);
            SaxionApp.drawText(resultMessage, input.getX(), 10, 15);
        }

        if (selectedStation != null) {
            SaxionApp.setTextDrawingColor(Color.WHITE);
            SaxionApp.drawText("Code: " + selectedStation.code(), input.getX(), 125, 15);
            SaxionApp.drawText("Naam: " + selectedStation.name(), input.getX(), 150, 15);
            SaxionApp.drawText("Type: " + selectedStation.type(), input.getX(), 175, 15);
        }

        if (currentMatches != null && currentMatches.getSize() > 1) {
            SaxionApp.setTextDrawingColor(Color.WHITE);
            SaxionApp.drawText("Kies een station:", input.getX(), 125, 15);
            for (Button btn : selectionButtons) {
                btn.draw();
            }
        }
    }

    @Override
    public void onWindowMouseEvent(nl.saxion.app.interaction.MouseEvent mouseEvent) {
        backButton.onWindowMouseEvent(mouseEvent);
        searchButton.onWindowMouseEvent(mouseEvent);
        input.onWindowMouseEvent(mouseEvent);
        dispatchMouseEventToButtons(selectionButtons, mouseEvent);
    }

    @Override
    public void onWindowKeyboardEvent(nl.saxion.app.interaction.KeyboardEvent keyboardEvent) {
        input.onWindowKeyboardEvent(keyboardEvent);
    }
}