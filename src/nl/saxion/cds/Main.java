package nl.saxion.cds;

import nl.saxion.app.SaxionApp;
import nl.saxion.cds.application.RailwayNetwork;
import nl.saxion.cds.application.frame.ExtendedGameLoop;
import nl.saxion.cds.application.frame.Menu;
import nl.saxion.cds.application.panel.RoutePanel;
import nl.saxion.cds.application.panel.StationInformationPanel;

public class Main extends ExtendedGameLoop {

    private RailwayNetwork network;
    private StationInformationPanel stationPanel;
    private RoutePanel routePanel;
    private Menu menu;

    public Main(int windowWidth, int windowHeight) {
        super(windowWidth, windowHeight);
    }

    public static void main(String[] args) {
        SaxionApp.startGameLoop(new Main(1400, 800), 1400, 800, 30);
    }

    @Override
    public void init() {
        network = new RailwayNetwork("resources/stations.csv", "resources/tracks.csv");

        stationPanel = new StationInformationPanel(network);
        routePanel = new RoutePanel(network);
        menu = new Menu(stationPanel, routePanel);

        stationPanel.setMenu(menu);
        routePanel.setMenu(menu);

        addItem(menu);
        addItem(stationPanel);
        addItem(routePanel);

        stationPanel.setVisible(false);
        routePanel.setVisible(false);
        menu.setVisible(true);

        super.init();
    }
}