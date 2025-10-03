package nl.saxion.cds.application.panel;

import nl.saxion.app.SaxionApp;
import nl.saxion.app.interaction.KeyboardEvent;
import nl.saxion.app.interaction.MouseEvent;
import nl.saxion.cds.application.Station;
import nl.saxion.cds.application.frame.Button;
import nl.saxion.cds.application.frame.InputBox;
import nl.saxion.cds.application.frame.Item;
import nl.saxion.cds.collection.SaxList;
import nl.saxion.cds.csv.CsvSource;
import nl.saxion.cds.csv.StationReader;

import java.awt.*;

import static nl.saxion.cds.application.frame.Utils.*;

public class StationInformationPanel extends Item {
    private static final int BUTTON_WIDTH = 250;
    private static final int BUTTON_HEIGHT = 50;
    private static final int SELECTION_BUTTON_SPACING = 5;

    private int windowWidth;
    private int windowHeight;

    private Button backButton;
    private Button searchButton;
    private InputBox input;
    private SaxList<Button> selectionButtons;

    private SaxList<Station> stations;
    private SaxList<Station> currentMatches;
    private Station selectedStation;

    private String resultMessage = "";

    private Item menuToShow;

    @Override
    public void onInit(int windowWidth, int windowHeight) {
        this.windowWidth = windowWidth;
        this.windowHeight = windowHeight;

        stations = loadStations();
        initializeComponents();
    }

    public void setMenuToShow(Item menu) {
        this.menuToShow = menu;
    }

    private SaxList<Station> loadStations() {
        CsvSource<Station> reader = new StationReader("resources/stations.csv");
        return reader.readAll();
    }

    private void initializeComponents() {
        backButton = new Button(
                windowWidth - BUTTON_WIDTH - 20,
                windowHeight - BUTTON_HEIGHT - 20,
                BUTTON_WIDTH,
                BUTTON_HEIGHT,
                "Terug naar Menu",
                this::goBackToMenu
        );

        input = new InputBox(
                windowWidth / 2,
                BUTTON_HEIGHT + 10,
                BUTTON_WIDTH,
                BUTTON_HEIGHT,
                "Voer tekst in:",
                this::handleStationSearch
        );

        searchButton = new Button(
                windowWidth - BUTTON_WIDTH - 20,
                BUTTON_HEIGHT + 10,
                BUTTON_WIDTH,
                BUTTON_HEIGHT,
                "Zoek Station",
                this::handleStationSearch
        );

        selectionButtons = new SaxList<>();
    }

    private void goBackToMenu() {
        this.setVisible(false);
        if (menuToShow != null) {
            menuToShow.setVisible(true);
        }
    }

    private void handleStationSearch() {
        resetSearchState();

        String inputText = input.getText();
        String validationError = validateSearchInput(inputText);

        if (validationError != null) {
            resultMessage = validationError;
            return;
        }

        currentMatches = findStations(stations, inputText);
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

    private void createSelectionButtons() {
        int rightX = windowWidth / 2;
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

    private void selectStation(Station station) {
        selectedStation = station;
        currentMatches = null;
        selectionButtons.clear();
    }

    @Override
    public void draw() {
        // buttons and input
        backButton.draw();
        searchButton.draw();
        input.draw();

        // Result message
        if (!resultMessage.isEmpty()) {
            SaxionApp.setTextDrawingColor(Color.RED);
            SaxionApp.drawText(resultMessage, windowWidth / 2, 10, 15);
        }

        // selected station
        if (selectedStation != null) {
            SaxionApp.setTextDrawingColor(Color.WHITE);
            SaxionApp.drawText("Code: " + selectedStation.code(), windowWidth / 2, 125, 15);
            SaxionApp.drawText("Naam: " + selectedStation.name(), windowWidth / 2, 125 + 25, 15);
            SaxionApp.drawText("Type: " + selectedStation.type(), windowWidth / 2, 125 + 50, 15);
        }

        // selection options
        if (currentMatches != null && currentMatches.getSize() > 1) {
            SaxionApp.setTextDrawingColor(Color.WHITE);
            SaxionApp.drawText("Kies een station:", windowWidth / 2, 125, 15);
            for (int i = 0; i < selectionButtons.getSize(); i++) {
                selectionButtons.getElementAt(i).draw();
            }
        }
    }

    @Override
    public void onWindowMouseEvent(MouseEvent mouseEvent) {
        backButton.onWindowMouseEvent(mouseEvent);
        searchButton.onWindowMouseEvent(mouseEvent);
        input.onWindowMouseEvent(mouseEvent);
        dispatchMouseEventToButtons(selectionButtons, mouseEvent);
    }

    @Override
    public void onWindowKeyboardEvent(KeyboardEvent keyboardEvent) {
        input.onWindowKeyboardEvent(keyboardEvent);
    }
}