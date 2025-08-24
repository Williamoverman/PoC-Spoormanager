package nl.saxion.cds.application;

public record Coordinate(String label, double latitude, double longitude) {
    /**
     * Calculate the distance in kilometers between this and another coordinate using the Haversine formula.
     * Code adopted from <a href="https://www.geeksforgeeks.org/haversine-formula-to-find-distance-between-two-points-on-a-sphere/">Geeks for Geeks</a>
     *
     * @param to calculating distance to this coordinate
     * @return distance in kilometers
     */
    public double haversineDistance(Coordinate to) {
        // distance between latitudes and longitudes
        double dLat = Math.toRadians(to.latitude - this.latitude);
        double dLon = Math.toRadians(to.longitude - this.longitude);

        // convert to radians
        double lat1 = Math.toRadians(this.latitude);
        double lat2 = Math.toRadians(to.latitude);

        // apply formulae
        double a = Math.pow(Math.sin(dLat / 2), 2) +
                           Math.pow(Math.sin(dLon / 2), 2) *
                                   Math.cos(lat1) *
                                   Math.cos(lat2);
        double rad = 6371;
        double c = 2 * Math.asin(Math.sqrt(a));
        return Math.round(rad * c * 10.0) / 10.0; // rounding to hectometers is specific enough for station distances
    }

    @Override
    public String toString() {
        return label;
    }
}
