package nl.saxion.cds.application.enums;
// have to ask teacher if im allowed to change the given station class
@Deprecated
public enum StationType {
    MEGASTATION("megastation"),
    FACULTATIEFSTATION("facultatiefStation"),
    INTERCITYSTATION("intercitystation"),
    KNOOPPUNTINTERCITYSTATION("knooppuntIntercitystation"),
    STOPTREINSTATION("stoptreinstation"),
    KNOOPPUNTSTOPTREINSTATION("knooppuntStoptreinstation"),
    SNELTREINSTATION("sneltreinstation"),
    KNOOPPUNTSNELTREINSTATION("knooppuntSneltreinstation");

    private final String name;

    StationType(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public static StationType fromString(String text) {
        for (StationType stationType : StationType.values()) {
            if (stationType.getName().equalsIgnoreCase(text)) {
                return stationType;
            }
        }
        throw new IllegalArgumentException("Station type: " + text + " not found");
    }
}
