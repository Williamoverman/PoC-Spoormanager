package nl.saxion.cds;

import nl.saxion.app.SaxionApp;

public class Main extends ExtendedGameLoop {
    public Main(int windowWidth, int windowHeight) {
        super(windowWidth, windowHeight);
    }

    public static void main(String[] args) {
        SaxionApp.startGameLoop(new Main(1400, 800), 1400, 800, 10);
    }
}
