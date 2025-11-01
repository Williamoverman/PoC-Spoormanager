package nl.saxion.cds.application.panel;

import nl.saxion.app.SaxionApp;
import nl.saxion.cds.application.RailwayNetwork;
import nl.saxion.cds.application.Station;
import nl.saxion.cds.application.frame.*;
import nl.saxion.cds.application.frame.Button;
import nl.saxion.cds.application.frame.Menu;
import nl.saxion.cds.collection.*;
import java.awt.*;

public class RoutePanel extends Item {
    private RailwayNetwork network;
    private Menu menuToShow;
    private Button backBtn, resetBtn, routeBtn, tripBtn, mcstBtn;
    private String mode = "route";
    private SaxList<Station> selected = new SaxList<>();
    private SaxList<SaxGraph<Station>.DirectedEdge> path;
    private SaxQueue<SaxList<SaxGraph<Station>.DirectedEdge>> tripPaths;
    private SaxGraph<Station> mcst;
    private SaxList<Integer> stationX = new SaxList<>();
    private SaxList<Integer> stationY = new SaxList<>();

    public RoutePanel(RailwayNetwork network) {
        this.network = network;
    }

    public void setMenu(Menu menu) {
        this.menuToShow = menu;
    }

    @Override
    public void onInit(int w, int h) {
        backBtn = new Button(w-270, h-70, 250, 50, "Terug", this::goBackToMenu);
        resetBtn = new Button(w-530, h-70, 250, 50, "Reset", this::reset);
        routeBtn = new Button(920, 40, 150, 35, "Route", () -> setMode("route"));
        tripBtn = new Button(920, 80, 150, 35, "Round trip", () -> setMode("roundtrip"));
        mcstBtn = new Button(920, 120, 150, 35, "MCST", () -> setMode("mcst"));
        calcPositions();
    }

    private void goBackToMenu() {
        this.setVisible(false);
        menuToShow.setVisible(true);
    }

    /**
     * sets the current mode for this panel
     * @param mode the new mode
     */
    private void setMode(String mode) {
        this.mode = mode;
        reset();
        if (this.mode.equals("mcst"))
            mcst = network.minimumCostSpanningTree();
    }

    /**
     * calculates positions for the stations on the map
     */
    private void calcPositions() {
        Station hdr = network.getStationByCode("HDR");
        Station mt = network.getStationByCode("MT");
        Station dz = network.getStationByCode("DZ");

        double minLon = hdr.coordinate().longitude(), maxLon = dz.coordinate().longitude();
        double minLat = hdr.coordinate().latitude(), maxLat = mt.coordinate().latitude();

        stationX.clear();
        stationY.clear();
        SaxList<Station> all = network.getAllStations();
        for (int i = 0; i < all.getSize(); i++) {
            Station s = all.getElementAt(i);
            stationX.addElement((int) ((s.coordinate().longitude()-minLon) / (maxLon - minLon) * 356 + 240));
            stationY.addElement((int) ((s.coordinate().latitude()-minLat) / (maxLat - minLat) * 576 + 160));
        }
    }

    /**
     * resets selections
     */
    private void reset() {
        selected.clear();
        path = null;
        tripPaths = null;
        if (!mode.equals("mcst"))
            mcst = null;
    }

    /**
     * handles station selection for route and round trip
     * @param station selected station
     */
    private void selectStation(Station station) {
        if (mode.equals("route")) {
            if (selected.getSize() == 0)
                selected.addElement(station);
            else if (selected.getSize() == 1 && !station.equals(selected.getElementAt(0))) {
                selected.addElement(station);
                path = network.shortestPath(selected.getElementAt(0), selected.getElementAt(1));
            } else {
                selected.clear();
                selected.addElement(station);
                path = null;
            }
        } else if (mode.equals("roundtrip")) {
            boolean found = false;
            for (int i = 0; i < selected.getSize(); i++) {
                if (selected.getElementAt(i).equals(station)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                selected.addElement(station);
                if (selected.getSize() >= 3)
                    tripPaths = network.roundTrip(selected);
            }
        }
    }

    @Override
    public void draw() {
        SaxList<Station> all = network.getAllStations();
        for (int i = 0; i < all.getSize(); i++) {
            SaxionApp.setFill(Color.ORANGE);
            SaxionApp.drawCircle(stationX.getElementAt(i), stationY.getElementAt(i), 3);
        }

        if (mode.equals("route") && path != null)
            drawPath(path, all, Color.RED);
        if (mode.equals("roundtrip") && tripPaths != null)
            for (SaxList<SaxGraph<Station>.DirectedEdge> p : tripPaths) {
                drawPath(p, all, Color.BLUE);
            }
        if (mode.equals("mcst") && mcst != null)
            drawMCST(all);

        for (int i = 0; i < selected.getSize(); i++) {
            Station station = selected.getElementAt(i);
            int index = all.getIndexOfElement(station);
            SaxionApp.setFill(mode.equals("route") && i == 0 ? Color.GREEN : Color.RED);
            SaxionApp.drawCircle(stationX.getElementAt(index), stationY.getElementAt(index), 9);
            SaxionApp.setTextDrawingColor(Color.WHITE);
            SaxionApp.drawText(station.name(), stationX.getElementAt(index), stationY.getElementAt(index)-25, 14);
        }

        drawInfo();
        routeBtn.draw();
        tripBtn.draw();
        mcstBtn.draw();
        backBtn.draw();
        resetBtn.draw();
    }

    private void drawPath(SaxList<SaxGraph<Station>.DirectedEdge> paths, SaxList<Station> all, Color c) {
        SaxionApp.setBorderColor(c);
        SaxionApp.setBorderSize(3);
        for (SaxGraph<Station>.DirectedEdge edge : paths) {
            int fromIndex = all.getIndexOfElement(edge.from());
            int toIndex = all.getIndexOfElement(edge.to());
            if (fromIndex != -1 && toIndex != -1)
                SaxionApp.drawLine(stationX.getElementAt(fromIndex), stationY.getElementAt(fromIndex), stationX.getElementAt(toIndex), stationY.getElementAt(toIndex));
        }
    }

    private void drawMCST(SaxList<Station> all) {
        SaxionApp.setBorderColor(Color.GREEN);
        SaxionApp.setBorderSize(2);
        for (Station from : all) {
            int fromIndex = all.getIndexOfElement(from);
            for (SaxGraph<Station>.DirectedEdge edge : mcst.getEdges(from)) {
                if (edge.to().equals(from))
                    continue;
                int toIndex = all.getIndexOfElement(edge.to());
                if (fromIndex != -1 && toIndex != -1)
                    SaxionApp.drawLine(stationX.getElementAt(fromIndex), stationY.getElementAt(fromIndex), stationX.getElementAt(toIndex), stationY.getElementAt(toIndex));
            }
        }
    }

    private void drawInfo() {
        int x = 700, y = 40;
        switch (mode) {
            case "route" -> {
                SaxionApp.drawText("Kortste Route", x, y, 20);
                y += 35;
                if (selected.getSize() > 0)
                    SaxionApp.drawText("Van: " + selected.getElementAt(0).name(), x, y, 16);
                y += 25;
                if (selected.getSize() > 1) {
                    SaxionApp.drawText("Naar: " + selected.getElementAt(1).name(), x, y, 16);
                    y += 25;
                    if (path != null)
                        SaxionApp.drawText(String.format("Lengte: %.1f km", network.getPathLength(path)), x, y, 16);
                }
            }
            case "roundtrip" -> {
                SaxionApp.drawText("Round trip", x, y, 20);
                y += 35;
                SaxionApp.drawText("Stations (" + selected.getSize() + "):", x, y, 16);
                y += 25;
                for (int i = 0; i < selected.getSize(); i++) {
                    SaxionApp.drawText((i + 1) + ". " + selected.getElementAt(i).name(), x, y, 14);
                    y += 20;
                }
                if (tripPaths != null) {
                    y += 5;
                    double length = 0;
                    for (SaxList<SaxGraph<Station>.DirectedEdge> p : tripPaths) length += network.getPathLength(p);
                    SaxionApp.drawText(String.format("Lengte: %.1f km", length), x, y, 16);
                }
            }
            case "mcst" -> {
                SaxionApp.drawText("MCST", x, y, 20);
                y += 35;
                if (mcst != null)
                    SaxionApp.drawText(String.format("Totale lengte: %.1f km", mcst.getTotalWeight()), x, y, 16);
            }
        }
    }

    @Override
    public void onWindowMouseEvent(nl.saxion.app.interaction.MouseEvent e) {
        if (e.isLeftMouseButton() && e.isMouseUp() && !mode.equals("mcst")) {
            SaxList<Station> all = network.getAllStations();
            for (int i = 0; i < all.getSize(); i++) {
                if (Math.hypot(e.getX() - stationX.getElementAt(i), e.getY() - stationY.getElementAt(i)) <= 4) {
                    selectStation(all.getElementAt(i));
                    break;
                }
            }
        }
        routeBtn.onWindowMouseEvent(e);
        tripBtn.onWindowMouseEvent(e);
        mcstBtn.onWindowMouseEvent(e);
        backBtn.onWindowMouseEvent(e);
        resetBtn.onWindowMouseEvent(e);
    }
}