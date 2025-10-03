package nl.saxion.cds;

import nl.saxion.app.SaxionApp;
import nl.saxion.cds.application.frame.ExtendedGameLoop;
import nl.saxion.cds.application.frame.Menu;
import nl.saxion.cds.application.panel.*;

public class Main extends ExtendedGameLoop {
    public Main(int windowWidth, int windowHeight) {
        super(windowWidth, windowHeight);
    }

    public static void main(String[] args) {
        SaxionApp.startGameLoop(new Main(1400, 800), 1400, 800, 10);
    }

    @Override
    public void init() {
        StationInformationPanel stationInformationPanel = new StationInformationPanel();
        stationInformationPanel.setVisible(false);
        items.addElement(stationInformationPanel);

        Menu menu = new Menu(stationInformationPanel);
        items.addElement(menu);

        stationInformationPanel.setMenuToShow(menu);

        super.init();
    }
}
